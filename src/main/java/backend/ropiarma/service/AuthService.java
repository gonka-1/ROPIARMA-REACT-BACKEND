package backend.ropiarma.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import backend.ropiarma.models.dto.AuthResponse;
import backend.ropiarma.models.dto.LoginRequest;
import backend.ropiarma.models.dto.RegistroRequest;
import backend.ropiarma.models.entities.Usuario;
import backend.ropiarma.repository.UsuarioRepository;
import backend.ropiarma.security.JwtService;

@Service
public class AuthService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtService jwtService;

    public boolean registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            return false;
        }
        Usuario usuario = new Usuario();
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        usuario.setRut(request.getRut());
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setTelefono(request.getTelefono());
        usuario.setCalle(request.getCalle());
        usuario.setNumeracion(request.getNumeracion());
        usuario.setComuna(request.getComuna());
        usuario.setCiudad(request.getCiudad());
        usuario.setRegion(request.getRegion());
        usuario.setRol("CLIENTE");
        
        usuarioRepository.save(usuario);
        return true;
    }

    public AuthResponse login(LoginRequest request) {
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail()).orElse(null);
        if (usuario == null || !passwordEncoder.matches(request.getPassword(), usuario.getPassword())) {
            return null;
        }
        String token = jwtService.generarToken(usuario.getEmail());
        return new AuthResponse(
            token,
            "Bearer",
            jwtService.getExpiracionSegundos(),
            usuario.getRol(),
            usuario.getNombre(),
            usuario.getApellido(),
            usuario.getEmail(),
            usuario.getTelefono(),
            usuario.getCalle(),
            usuario.getNumeracion(),
            usuario.getComuna(),
            usuario.getCiudad(),
            usuario.getRegion(),
            usuario.getIdUsuario()
        );
    }
}