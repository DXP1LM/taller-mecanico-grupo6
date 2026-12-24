package pe.edu.taller_backend.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pe.edu.taller_backend.entity.Repuesto;

public interface RepuestoRepository extends JpaRepository<Repuesto, Long> {

    boolean existsByCodigo(String codigo);

    boolean existsByCodigoAndIdNot(String codigo, Long id);

    @Query("""
            SELECT r FROM Repuesto r
            WHERE (:buscar IS NULL OR :buscar = ''
                   OR LOWER(r.nombre) LIKE LOWER(CONCAT('%', :buscar, '%'))
                   OR LOWER(r.codigo) LIKE LOWER(CONCAT('%', :buscar, '%')))
              AND (:categoria IS NULL OR :categoria = ''
                   OR LOWER(r.categoria) = LOWER(:categoria))
              AND (:stockBajo = false OR r.stock < r.stockMinimo)
            """)
    Page<Repuesto> buscar(
            @Param("buscar") String buscar,
            @Param("categoria") String categoria,
            @Param("stockBajo") boolean stockBajo,
            Pageable pageable);
}
