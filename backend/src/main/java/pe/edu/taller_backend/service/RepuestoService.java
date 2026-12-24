package pe.edu.taller_backend.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import pe.edu.taller_backend.dto.RepuestoRequest;
import pe.edu.taller_backend.dto.RepuestoResponse;
import pe.edu.taller_backend.entity.Repuesto;
import pe.edu.taller_backend.repository.RepuestoRepository;

@Service
public class RepuestoService {

    private final RepuestoRepository repository;

    public RepuestoService(RepuestoRepository repository) {
        this.repository = repository;
    }

    public Page<RepuestoResponse> listar(String buscar, String categoria, boolean stockBajo, Pageable pageable) {
        String filtroBuscar = (buscar == null || buscar.isBlank()) ? null : buscar.trim();
        String filtroCategoria = (categoria == null || categoria.isBlank()) ? null : categoria.trim();
        return repository.buscar(filtroBuscar, filtroCategoria, stockBajo, pageable)
                .map(this::aRespuesta);
    }

    public RepuestoResponse obtener(Long id) {
        return aRespuesta(buscarPorId(id));
    }

    public RepuestoResponse crear(RepuestoRequest request) {
        String codigo = request.codigo().trim().toUpperCase();
        if (repository.existsByCodigo(codigo)) {
            throw codigoRepetido();
        }
        Repuesto repuesto = new Repuesto();
        copiar(request, codigo, repuesto);
        repuesto.setActivo(true);
        return aRespuesta(repository.save(repuesto));
    }

    public RepuestoResponse actualizar(Long id, RepuestoRequest request) {
        Repuesto repuesto = buscarPorId(id);
        String codigo = request.codigo().trim().toUpperCase();
        if (repository.existsByCodigoAndIdNot(codigo, id)) {
            throw codigoRepetido();
        }
        copiar(request, codigo, repuesto);
        return aRespuesta(repository.save(repuesto));
    }

    public void desactivar(Long id) {
        Repuesto repuesto = buscarPorId(id);
        repuesto.setActivo(false);
        repository.save(repuesto);
    }

    private Repuesto buscarPorId(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Repuesto no encontrado"));
    }

    private ResponseStatusException codigoRepetido() {
        return new ResponseStatusException(HttpStatus.CONFLICT, "El codigo del repuesto ya existe");
    }

    private void copiar(RepuestoRequest r, String codigo, Repuesto repuesto) {
        repuesto.setCodigo(codigo);
        repuesto.setNombre(r.nombre().trim());
        repuesto.setCategoria(r.categoria() == null ? null : r.categoria().trim());
        repuesto.setStock(r.stock());
        repuesto.setStockMinimo(r.stockMinimo());
        repuesto.setPrecioVenta(r.precioVenta());
    }

    private RepuestoResponse aRespuesta(Repuesto r) {
        return new RepuestoResponse(
                r.getId(),
                r.getCodigo(),
                r.getNombre(),
                r.getCategoria(),
                r.getStock(),
                r.getStockMinimo(),
                r.getPrecioVenta(),
                r.getActivo());
    }
}
