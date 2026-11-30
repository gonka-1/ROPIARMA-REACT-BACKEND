package backend.ropiarma.models.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AuthResponse {
    private String token;
    private String tipo;
    private long expiraEn;
    private String rol;
    private String nombre;
    private String apellido;
    private String email;
    private String telefono;
    private String calle;
    private String numeracion;
    private String comuna;
    private String ciudad;
    private String region;
    private int idUsuario;
}