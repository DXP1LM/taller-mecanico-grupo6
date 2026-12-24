package pe.edu.taller_backend.service;


import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import pe.edu.taller_backend.entity.*;
import pe.edu.taller_backend.repository.*;

@Service
public class UsuarioDetailsService implements UserDetailsService {

    private final UsuarioRepository repository;

    public UsuarioDetailsService(UsuarioRepository repository) {
        this.repository = repository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) {
        Usuario u = repository.findByCorreo(correo)
                .orElseThrow(() -> new UsernameNotFoundException("No existe"));
        return User.withUsername(u.getCorreo())
                .password(u.getPasswordHash())
                .roles(u.getRol().getNombre())
                .disabled(!u.isActivo())
                .build();
    }
}
