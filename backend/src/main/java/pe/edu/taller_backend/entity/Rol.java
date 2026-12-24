package pe.edu.taller_backend.entity;

import jakarta.persistence.*;


@Entity
@Table(name = "rol")
public class Rol {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, unique = true, length = 30)
    private String nombre;

    public Integer getId() { return id; }
    public String getNombre() { return nombre; }
}
