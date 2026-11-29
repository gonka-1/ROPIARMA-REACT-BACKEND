package backend.ropiarma.models.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Data
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int idUsuario;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(nullable = false)
    private String nombre;

    @Column(nullable = false)
    private String apellido;

    @Column(nullable = false)
    private String rol;

    // --- Campos adicionales para Clientes ---
    @Column(nullable = true)
    private String telefono;

    @Column(nullable = true)
    private String region;
    
    // --- Campos adicionales para Empleados ---
    @Column(nullable = true)
    private String rut;

    @Column(nullable = true)
    private String cargo;

    @Column(nullable = true)
    private String estado;
    
    @Column(nullable = true)
    private String calle;

    @Column(nullable = true)
    private String numeracion;

    @Column(nullable = true)
    private String comuna;

    @Column(nullable = true)
    private String ciudad;
  
}