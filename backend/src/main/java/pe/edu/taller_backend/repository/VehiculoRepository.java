package pe.edu.taller_backend.repository;

import java.util.List;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller_backend.entity.Vehiculo;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    boolean existsByPlaca(String placa);

    boolean existsByPlacaAndIdNot(String placa, Long id);

    boolean existsByClienteId(Long clienteId);

    List<Vehiculo> findByClienteId(Long clienteId);

    Page<Vehiculo> findByPlacaContainingIgnoreCase(String placa, Pageable pageable);
}
