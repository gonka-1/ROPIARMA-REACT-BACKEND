package backend.ropiarma.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import backend.ropiarma.models.entities.Usuario;
import backend.ropiarma.repository.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public List<Usuario> listarPorRol(String rol) {
        return usuarioRepository.findByRol(rol);
    }

    public Usuario crearCliente(Usuario cliente) {
        cliente.setRol("CLIENTE");
        if (cliente.getApellido() == null) cliente.setApellido("");
        if (cliente.getPassword() == null || cliente.getPassword().isEmpty()) {
            cliente.setPassword(passwordEncoder.encode("Cliente123."));
        }
        return usuarioRepository.save(cliente);
    }

    public Usuario crearEmpleado(Usuario empleado) {
        empleado.setRol("EMPLEADO");
        if (empleado.getApellido() == null) empleado.setApellido("");
        // Genera un email interno automático usando el RUT ya que email es obligatorio y único
        if (empleado.getEmail() == null || empleado.getEmail().isEmpty()) {
            String rutLimpio = empleado.getRut().replace(".", "").replace("-", "");
            empleado.setEmail(rutLimpio + "@huertohogar.cl");
        }
        if (empleado.getPassword() == null || empleado.getPassword().isEmpty()) {
            empleado.setPassword(passwordEncoder.encode("Empleado123."));
        }
        return usuarioRepository.save(empleado);
    }

    public Optional<Usuario> actualizar(int id, Usuario datos) {
        return usuarioRepository.findById(id).map(u -> {
            u.setNombre(datos.getNombre());
            if (datos.getEmail() != null && !datos.getEmail().isEmpty()) u.setEmail(datos.getEmail());
            if (datos.getTelefono() != null) u.setTelefono(datos.getTelefono());
            if (datos.getRegion() != null) u.setRegion(datos.getRegion());
            if (datos.getRut() != null) u.setRut(datos.getRut());
            if (datos.getCargo() != null) u.setCargo(datos.getCargo());
            if (datos.getEstado() != null) u.setEstado(datos.getEstado());
            return usuarioRepository.save(u);
        });
    }

    public boolean eliminar(int id) {
        if (usuarioRepository.existsById(id)) {
            usuarioRepository.deleteById(id);
            return true;
        }
        return false;
    }
}