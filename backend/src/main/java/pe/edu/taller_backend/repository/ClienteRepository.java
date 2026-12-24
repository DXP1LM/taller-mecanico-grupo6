package pe.edu.taller_backend.repository;


import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.taller_backend.entity.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    boolean existsByNumeroDocumento(String numeroDocumento);

    boolean existsByNumeroDocumentoAndIdNot(String numeroDocumento, Long id);

    Page<Cliente> findByNombresContainingIgnoreCaseOrNumeroDocumentoContaining(
            String nombres, String numeroDocumento, Pageable pageable);
}

