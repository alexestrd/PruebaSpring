package com.mifel.PruebaMifel.service.impl;

import com.mifel.PruebaMifel.dto.UserRegister;
import com.mifel.PruebaMifel.dto.UserResponse;
import com.mifel.PruebaMifel.model.Roles;
import com.mifel.PruebaMifel.model.Usuarios;
import com.mifel.PruebaMifel.repository.RolRepository;
import com.mifel.PruebaMifel.repository.UsuarioRepository;
import com.mifel.PruebaMifel.service.UserService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class UserServiceImpl implements UserService {

    private final UsuarioRepository usuarioRepo;
    private final RolRepository rolRepo;
    private final PasswordEncoder encoder;

    public UserServiceImpl(UsuarioRepository usuarioRepo, RolRepository rolRepo, PasswordEncoder encoder) {
        this.usuarioRepo = usuarioRepo;
        this.rolRepo = rolRepo;
        this.encoder = encoder;
    }

    @Override
    public UserResponse registrar(UserRegister user) {
        if (usuarioRepo.existsByCorreo(user.getCorreo())) {
            throw new IllegalArgumentException("El correo ya está registrado: " + user.getCorreo());
        }

        Roles rol = rolRepo.findById(user.getIdRol())
                .orElseThrow(() -> new IllegalArgumentException("No existe el rol con id " + user.getIdRol()));

        Integer idRol = rol.getIdRol();

        LocalDateTime fechaActual = LocalDateTime.now();

        Usuarios u = new Usuarios();
        u.setNombre(user.getNombre().trim());
        u.setApellidoP(user.getApellidoP().trim());
        u.setApellidoM(user.getApellidoM().trim());
        u.setCorreo(user.getCorreo().trim().toLowerCase());
        u.setIdRol(idRol);
        u.setContrasena(encoder.encode(user.getContrasena()));
        u.setEstatus(true);
        u.setFechaCreacion(fechaActual);

        Usuarios saved = usuarioRepo.save(u);

        String nombreCompleto = saved.getNombre() + " " + saved.getApellidoP() + " " + saved.getApellidoM();
        String rolNombre = rol.getNombre();
        return new UserResponse(saved.getIdUsuario(), nombreCompleto, saved.getCorreo(), rolNombre, saved.getEstatus());
    }
}
