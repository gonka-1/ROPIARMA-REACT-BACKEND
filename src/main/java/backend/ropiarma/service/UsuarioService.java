package backend.ropiarma.service;

import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import backend.ropiarma.models.entities.Carrito;
import backend.ropiarma.models.entities.Usuario;
import backend.ropiarma.repository.UsuarioRepository;

import org.springframework.transaction.annotation.Transactional;
import backend.ropiarma.models.entities.Carrito;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private CarritoService carritoService;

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

    public Usuario crearEmpleado(Usuario emp) {
        if (emp.getRut() == null || emp.getRut().isBlank()) {
            throw new IllegalArgumentException("El RUT es obligatorio");
        }
        if (emp.getEmail() == null || emp.getEmail().isBlank()) {
            throw new IllegalArgumentException("El correo electrónico es obligatorio");
        }
        if (usuarioRepository.existsByEmail(emp.getEmail())) {
            throw new IllegalArgumentException("Ya existe un usuario registrado con ese correo");
        }
        emp.setRol("EMPLEADO");
        if (emp.getEstado() == null || emp.getEstado().isBlank()) {
            emp.setEstado("Activo");
        }
        // Contraseña por defecto encriptada (puedes inyectar PasswordEncoder si aún no lo tienes aquí)
        if (emp.getPassword() == null || emp.getPassword().isBlank()) {
            emp.setPassword("empleado_sin_acceso");
        }
        return usuarioRepository.save(emp);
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
            if (datos.getRut() != null) u.setRut(datos.getRut());
            return usuarioRepository.save(u);
        });
    }

        @Transactional
        public boolean eliminar(int id) {
            if (!usuarioRepository.existsById(id)) {
                return false;
            }
            for (Carrito c : carritoService.listarPorUsuario(id)) {
                carritoService.eliminar(c.getIdCarrito());
            }
            usuarioRepository.deleteById(id);
            usuarioRepository.flush();
            return true;
        }
}
