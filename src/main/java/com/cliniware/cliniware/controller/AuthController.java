package com.cliniware.cliniware.controller;

import com.cliniware.cliniware.model.Usuario;
import com.cliniware.cliniware.repository.UsuarioRepository;
import com.cliniware.cliniware.security.JwtUtil;
import com.cliniware.cliniware.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final UsuarioRepository usuarioRepository;
    private final UsuarioService usuarioService;
    private final JwtUtil jwtUtil;

    public record LoginRequest(String username, String password) {}

    public record RegistroRequest(String username, String password, String nombre, Usuario.Rol rol) {}

    public record AuthResponse(String token, String username, String nombre, String rol) {}

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest req) {
        try {
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(req.username(), req.password()));
        } catch (BadCredentialsException e) {
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas");
        }
        Usuario usuario = usuarioRepository.findByUsername(req.username())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Credenciales inválidas"));
        String token = jwtUtil.generarToken(usuario.getUsername(), usuario.getRol().name());
        return ResponseEntity.ok(new AuthResponse(token, usuario.getUsername(), usuario.getNombre(), usuario.getRol().name()));
    }

    @PostMapping("/registro")
    public ResponseEntity<Usuario> registro(@RequestBody RegistroRequest req) {
        Usuario usuario = usuarioService.crear(req.username(), req.password(), req.nombre(), req.rol());
        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
}
