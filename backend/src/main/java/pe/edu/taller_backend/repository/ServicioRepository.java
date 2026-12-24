package pe.edu.taller_backend.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller_backend.entity.Servicio;

public interface ServicioRepository extends JpaRepository<Servicio, Integer> {

    boolean existsByNombreIgnoreCase(String nombre);

    boolean existsByNombreIgnoreCaseAndIdNot(String nombre, Integer id);

    List<Servicio> findByActivoTrue();

    List<Servicio> findByActivoTrueAndNombreContainingIgnoreCase(String nombre);
}
