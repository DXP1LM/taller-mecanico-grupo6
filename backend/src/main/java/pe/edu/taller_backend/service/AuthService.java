package pe.edu.taller_backend.service;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.List;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;
import pe.edu.taller_backend.dto.*;
import pe.edu.taller_backend.repository.UsuarioRepository;
import pe.edu.taller_backend.entity.Usuario;

@Service
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final JwtEncoder jwtEncoder;
    private final UsuarioRepository repository;
    private final long minutos;

    public AuthService(AuthenticationManager authenticationManager, JwtEncoder jwtEncoder,
                       UsuarioRepository repository, @Value("${app.jwt.minutos}") long minutos) {
        this.authenticationManager = authenticationManager;
        this.jwtEncoder = jwtEncoder;
        this.repository = repository;
        this.minutos = minutos;
    }

    public LoginResponse login(LoginRequest request) {
        // 1. Comprueba correo y clave (si fallan, lanza una excepcion)
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.correo(), request.password()));

        // 2. Arma el token con el usuario, su rol y la hora de vencimiento
        Usuario usuario = repository.findByCorreo(request.correo()).orElseThrow();
        String rol = usuario.getRol().getNombre();
        Instant ahora = Instant.now();
        JwtClaimsSet datos = JwtClaimsSet.builder()
                .subject(usuario.getCorreo())
                .issuedAt(ahora)
                .expiresAt(ahora.plus(minutos, ChronoUnit.MINUTES))
                .claim("roles", List.of(rol))
                .build();

        // 3. Lo firma
        String token = jwtEncoder.encode(JwtEncoderParameters.from(
                JwsHeader.with(MacAlgorithm.HS256).build(), datos)).getTokenValue();
        return new LoginResponse(token, usuario.getNombre(), rol);
    }

    public UsuarioActual actual(String correo) {
        Usuario u = repository.findByCorreo(correo).orElseThrow();
        return new UsuarioActual(u.getId(), u.getNombre(), u.getCorreo(), u.getRol().getNombre());
    }

}