package pe.edu.taller_backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.taller_backend.dto.ClienteRequest;
import pe.edu.taller_backend.dto.ClienteResponse;
import pe.edu.taller_backend.entity.Cliente;
import pe.edu.taller_backend.repository.ClienteRepository;
import pe.edu.taller_backend.repository.VehiculoRepository;

@Service
public class ClienteService {

    private final ClienteRepository repository;
    private final VehiculoRepository vehiculoRepository;

    public ClienteService(ClienteRepository repository, VehiculoRepository vehiculoRepository) {
        this.repository = repository;
        this.vehiculoRepository = vehiculoRepository;
    }

    public Page<ClienteResponse> listar(String buscar, Pageable pageable) {
        Page<Cliente> pagina = (buscar == null || buscar.isBlank())
                ? repository.findAll(pageable)
                : repository.findByNombresContainingIgnoreCaseOrNumeroDocumentoContaining(
                        buscar, buscar, pageable);
        return pagina.map(this::aRespuesta);
    }

    public ClienteResponse obtener(Long id) {
        return aRespuesta(buscarPorId(id));
    }

    public ClienteResponse crear(ClienteRequest request) {
        validarDocumento(request.tipoDocumento(), request.numeroDocumento());
        String numero = request.numeroDocumento().trim();
        if (repository.existsByNumeroDocumento(numero)) {
            throw documentoRepetido();
        }
        Cliente cliente = new Cliente();
        copiar(request, cliente);
        return aRespuesta(repository.save(cliente));
    }

    public ClienteResponse actualizar(Long id, ClienteRequest request) {
        Cliente cliente = buscarPorId(id);
        validarDocumento(request.tipoDocumento(), request.numeroDocumento());
        String numero = request.numeroDocumento().trim();
        if (repository.existsByNumeroDocumentoAndIdNot(numero, id)) {
            throw documentoRepetido();
        }
        copiar(request, cliente);
        return aRespuesta(repository.save(cliente));
    }

    public void eliminar(Long id) {
        Cliente cliente = buscarPorId(id);
        if (vehiculoRepository.existsByClienteId(id)) {
            throw new ResponseStatusException(HttpStatus.CONFLICT,
                    "No se puede eliminar el cliente porque tiene vehiculos asociados");
        }
        repository.delete(cliente);
    }

    private void validarDocumento(String tipoDocumento, String numeroDocumento) {
        String tipo = tipoDocumento.trim();
        String numero = numeroDocumento.trim();
        if ("DNI".equalsIgnoreCase(tipo) && !numero.matches("\\d{8}")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El DNI debe tener exactamente 8 digitos numericos");
        }
    }

    private Cliente buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));
    }

    private ResponseStatusException documentoRepetido() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "El documento ya existe");
    }

    private void copiar(ClienteRequest r, Cliente c) {
        c.setTipoDocumento(r.tipoDocumento().trim().toUpperCase());
        c.setNumeroDocumento(r.numeroDocumento().trim());
        c.setNombres(r.nombres().trim());
        c.setTelefono(r.telefono());
        c.setCorreo(r.correo());
        c.setDireccion(r.direccion());
    }

    private ClienteResponse aRespuesta(Cliente c) {
        return new ClienteResponse(c.getId(), c.getTipoDocumento(), c.getNumeroDocumento(),
                c.getNombres(), c.getTelefono(), c.getCorreo(), c.getDireccion());
    }
}
