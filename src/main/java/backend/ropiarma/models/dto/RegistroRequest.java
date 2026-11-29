package backend.ropiarma.models.dto;

import lombok.Data;

@Data
public class RegistroRequest {
    private String nombre;
    private String apellido;
    private String rut;
    private String email;
    private String password;
    private String rol;
    private String telefono;
    private String calle;
    private String numeracion;
    private String comuna;
    private String ciudad;
    private String region;
}