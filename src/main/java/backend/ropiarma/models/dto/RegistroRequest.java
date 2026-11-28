package backend.ropiarma.models.dto;

import jakarta.persistence.Column;
import lombok.Data;

@Data 
public class RegistroRequest {
    private String nombre;
    private String apellido;
    private String username;
    private String password;
    private String rol;
}
