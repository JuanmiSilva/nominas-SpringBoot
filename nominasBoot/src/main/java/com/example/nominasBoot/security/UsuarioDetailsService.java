package com.example.nominasBoot.security;

import com.example.nominasBoot.modelo.Usuario;
import com.example.nominasBoot.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

/**
 * Servicio que carga los usuarios desde la base de datos para que Spring
 * Security pueda autenticarlos.
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
@Service
public class UsuarioDetailsService implements UserDetailsService {

    /** Repositorio de usuarios. */
    private final UsuarioRepository repository;

    /**
     * Crea el servicio. Spring inyecta el repositorio.
     *
     * @param repository repositorio de usuarios
     */
    public UsuarioDetailsService(UsuarioRepository repository) {
        this.repository = repository;
    }

    /**
     * Busca un usuario por su nombre.
     *
     * @param username nombre de usuario
     * @return datos del usuario para Spring Security
     * @throws UsernameNotFoundException si el usuario no existe
     */
    @Override
    public UserDetails loadUserByUsername(String username)
            throws UsernameNotFoundException {
        Usuario u = repository.findById(username)
                .orElseThrow(() -> new UsernameNotFoundException(username));
        return User.withUsername(u.getUsername())
                .password(u.getPassword())
                .roles(u.getRol())
                .build();
    }
}