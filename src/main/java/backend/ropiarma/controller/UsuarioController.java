package backend.ropiarma.controller;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import backend.ropiarma.models.entities.Usuario;
import backend.ropiarma.service.UsuarioService;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    // --- CLIENTES ---
    @GetMapping("/clientes")
    public ResponseEntity<List<Usuario>> listarClientes() {
        return ResponseEntity.ok(usuarioService.listarPorRol("CLIENTE"));
    }

    @PostMapping("/clientes")
    public ResponseEntity<Usuario> crearCliente(@RequestBody Usuario cliente) {
        return ResponseEntity.ok(usuarioService.crearCliente(cliente));
    }

    // --- EMPLEADOS ---
    @GetMapping("/empleados")
    public ResponseEntity<List<Usuario>> listarEmpleados() {
        return ResponseEntity.ok(usuarioService.listarPorRol("EMPLEADO"));
    }

    @PostMapping("/empleados")
    public ResponseEntity<Usuario> crearEmpleado(@RequestBody Usuario empleado) {
        return ResponseEntity.ok(usuarioService.crearEmpleado(empleado));
    }

    // --- EDITAR Y ELIMINAR (Sirve para ambos) ---
    @PutMapping("/{id}")
    public ResponseEntity<Usuario> actualizar(@PathVariable int id, @RequestBody Usuario datos) {
        return usuarioService.actualizar(id, datos)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable int id) {
        return usuarioService.eliminar(id) 
                ? ResponseEntity.noContent().build() 
                : ResponseEntity.notFound().build();
    }
}