package com.mifel.PruebaMifel.security;

import com.mifel.PruebaMifel.model.Roles;
import com.mifel.PruebaMifel.model.Usuarios;

import com.mifel.PruebaMifel.repository.RolRepository;
import com.mifel.PruebaMifel.repository.UsuarioRepository;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.*;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class CustomUserDetailsService implements UserDetailsService {

    private final UsuarioRepository repo;
    private final RolRepository rolRepository;

    public CustomUserDetailsService(UsuarioRepository repo, RolRepository rolRepository) {
        this.repo = repo;
        this.rolRepository = rolRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String correo) throws UsernameNotFoundException {

        String finalCorreo = correo.trim().toLowerCase();
        Usuarios u = repo.findByCorreo(finalCorreo)
                .orElseThrow(() -> new UsernameNotFoundException("No existe el usuario: " + finalCorreo));
        Integer idrol = u.getIdRol();
        Roles rol = rolRepository.findById(idrol)
                .orElseThrow(() -> new IllegalArgumentException("No existe el rol con id " + idrol));
        String rolNombre = rol.getNombre();

        if (!rolNombre.startsWith("ROLE_")) {
            rolNombre = "ROLE_" + rolNombre;
        }


        return User.builder()
                .username(finalCorreo)
                .password(u.getContrasena())
                .disabled(!Boolean.TRUE.equals(u.getEstatus()))
                .authorities(Collections.singletonList(new SimpleGrantedAuthority(rolNombre)))
                .build();
    }

}
