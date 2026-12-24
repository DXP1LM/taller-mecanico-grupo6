package pe.edu.taller_backend.service;

import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.taller_backend.dto.ServicioRequest;
import pe.edu.taller_backend.dto.ServicioResponse;
import pe.edu.taller_backend.entity.Servicio;
import pe.edu.taller_backend.repository.ServicioRepository;

@Service
public class ServicioService {

    private final ServicioRepository repository;

    public ServicioService(ServicioRepository repository) {
        this.repository = repository;
    }

    public List<ServicioResponse> listar(String buscar) {
        List<Servicio> lista = (buscar == null || buscar.isBlank())
                ? repository.findByActivoTrue()
                : repository.findByActivoTrueAndNombreContainingIgnoreCase(buscar.trim());
        return lista.stream().map(this::aRespuesta).toList();
    }

    public ServicioResponse crear(ServicioRequest request) {
        String nombre = request.nombre().trim();
        if (repository.existsByNombreIgnoreCase(nombre)) {
            throw nombreRepetido();
        }
        Servicio servicio = new Servicio();
        copiar(request, nombre, servicio);
        servicio.setActivo(true);
        return aRespuesta(repository.save(servicio));
    }

    public ServicioResponse actualizar(Integer id, ServicioRequest request) {
        Servicio servicio = buscarPorId(id);
        String nombre = request.nombre().trim();
        if (repository.existsByNombreIgnoreCaseAndIdNot(nombre, id)) {
            throw nombreRepetido();
        }
        copiar(request, nombre, servicio);
        return aRespuesta(repository.save(servicio));
    }

    public void desactivar(Integer id) {
        Servicio servicio = buscarPorId(id);
        servicio.setActivo(false);
        repository.save(servicio);
    }

    private Servicio buscarPorId(Integer id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Servicio no encontrado"));
    }

    private ResponseStatusException nombreRepetido() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "El nombre del servicio ya existe");
    }

    private void copiar(ServicioRequest r, String nombre, Servicio servicio) {
        servicio.setNombre(nombre);
        servicio.setDescripcion(r.descripcion() == null ? null : r.descripcion().trim());
        servicio.setPrecioBase(r.precioBase());
    }

    private ServicioResponse aRespuesta(Servicio s) {
        return new ServicioResponse(
                s.getId(),
                s.getNombre(),
                s.getDescripcion(),
                s.getPrecioBase(),
                s.getActivo());
    }
}
