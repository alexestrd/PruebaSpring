package com.mifel.PruebaMifel.controller;

import com.mifel.PruebaMifel.dto.LoginDTO;
import com.mifel.PruebaMifel.dto.TokenDTO;
import com.mifel.PruebaMifel.dto.UserRegister;
import com.mifel.PruebaMifel.dto.UserResponse;
import com.mifel.PruebaMifel.security.JwtUtil;
import com.mifel.PruebaMifel.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.validation.Valid;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final AuthenticationManager authManager;
    private final JwtUtil jwt;
    private final UserService usuarioService;

    public AuthController(AuthenticationManager authManager, JwtUtil jwt, UserService usuarioService) {
        this.authManager = authManager;
        this.jwt = jwt;
        this.usuarioService = usuarioService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginDTO dto) {
        try {
            String correo = dto.getCorreo().trim().toLowerCase();
            var authReq = new UsernamePasswordAuthenticationToken(correo, dto.getContrasena());
            authManager.authenticate(authReq);
            String token = jwt.generate(correo, 1000L * 60 * 60); // 1h
            return ResponseEntity.ok(token);
        } catch (AuthenticationException ex) {
            return ResponseEntity.status(401).body("Credenciales inválidas");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(@Valid @RequestBody UserRegister req) {
        UserResponse resp = usuarioService.registrar(req);
        return ResponseEntity.ok(resp);
    }
}
