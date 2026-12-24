package pe.edu.taller_backend.service;

import java.time.Year;
import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.taller_backend.dto.VehiculoRequest;
import pe.edu.taller_backend.dto.VehiculoResponse;
import pe.edu.taller_backend.entity.Cliente;
import pe.edu.taller_backend.entity.Vehiculo;
import pe.edu.taller_backend.repository.ClienteRepository;
import pe.edu.taller_backend.repository.VehiculoRepository;

@Service
public class VehiculoService {

    private final VehiculoRepository repository;
    private final ClienteRepository clienteRepository;

    public VehiculoService(VehiculoRepository repository, ClienteRepository clienteRepository) {
        this.repository = repository;
        this.clienteRepository = clienteRepository;
    }

    public Page<VehiculoResponse> listar(String placa, Pageable pageable) {
        Page<Vehiculo> pagina = (placa == null || placa.isBlank())
                ? repository.findAll(pageable)
                : repository.findByPlacaContainingIgnoreCase(placa.trim(), pageable);
        return pagina.map(this::aRespuesta);
    }

    public VehiculoResponse obtener(Long id) {
        return aRespuesta(buscarPorId(id));
    }

    public VehiculoResponse crear(VehiculoRequest request) {
        Cliente cliente = buscarCliente(request.clienteId());
        String placa = normalizarYValidarPlaca(request.placa());
        validarAnio(request.anio());
        if (repository.existsByPlaca(placa)) {
            throw placaRepetida();
        }
        Vehiculo vehiculo = new Vehiculo();
        copiar(request, cliente, placa, vehiculo);
        return aRespuesta(repository.save(vehiculo));
    }

    public VehiculoResponse actualizar(Long id, VehiculoRequest request) {
        Vehiculo vehiculo = buscarPorId(id);
        Cliente cliente = buscarCliente(request.clienteId());
        String placa = normalizarYValidarPlaca(request.placa());
        validarAnio(request.anio());
        if (repository.existsByPlacaAndIdNot(placa, id)) {
            throw placaRepetida();
        }
        copiar(request, cliente, placa, vehiculo);
        return aRespuesta(repository.save(vehiculo));
    }

    public void eliminar(Long id) {
        Vehiculo vehiculo = buscarPorId(id);
        // Cuando exista OrdenServicio (Sprint 2): responder 409 si el vehiculo tiene ordenes asociadas
        repository.delete(vehiculo);
    }

    public List<VehiculoResponse> listarPorCliente(Long clienteId) {
        if (!clienteRepository.existsById(clienteId)) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado");
        }
        return repository.findByClienteId(clienteId).stream()
                .map(this::aRespuesta)
                .toList();
    }

    private Vehiculo buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Vehiculo no encontrado"));
    }

    private Cliente buscarCliente(Long clienteId) {
        return clienteRepository.findById(clienteId).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Cliente no encontrado"));
    }

    private String normalizarYValidarPlaca(String placaRaw) {
        String placa = placaRaw.trim().toUpperCase();
        if (!placa.matches("^[A-Z0-9-]{6,10}$")) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "La placa debe tener entre 6 y 10 caracteres (letras, numeros o guion)");
        }
        return placa;
    }

    private void validarAnio(Integer anio) {
        if (anio != null && anio > Year.now().getValue()) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                    "El anio del vehiculo no puede ser futuro");
        }
    }

    private ResponseStatusException placaRepetida() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "La placa ya existe");
    }

    private void copiar(VehiculoRequest r, Cliente cliente, String placa, Vehiculo v) {
        v.setCliente(cliente);
        v.setPlaca(placa);
        v.setMarca(r.marca().trim());
        v.setModelo(r.modelo().trim());
        v.setAnio(r.anio());
        v.setColor(r.color());
        v.setCombustible(r.combustible());
    }

    private VehiculoResponse aRespuesta(Vehiculo v) {
        return new VehiculoResponse(
                v.getId(),
                v.getCliente().getId(),
                v.getCliente().getNombres(),
                v.getPlaca(),
                v.getMarca(),
                v.getModelo(),
                v.getAnio(),
                v.getColor(),
                v.getCombustible());
    }
}
