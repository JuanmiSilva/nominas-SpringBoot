package com.example.nominasBoot.security;

import com.example.nominasBoot.modelo.Usuario;
import com.example.nominasBoot.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

/**
 * Crea los usuarios de prueba al arrancar si la tabla está vacía. Las
 * contraseñas se guardan cifradas con BCrypt.
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
@Component
public class UsuariosIniciales implements CommandLineRunner {

    /** Repositorio de usuarios. */
    private final UsuarioRepository repository;

    /** Codificador de contraseñas. */
    private final PasswordEncoder encoder;

    /**
     * Crea el componente. Spring inyecta sus dependencias.
     *
     * @param repository repositorio de usuarios
     * @param encoder codificador de contraseñas
     */
    public UsuariosIniciales(UsuarioRepository repository, PasswordEncoder encoder) {
        this.repository = repository;
        this.encoder = encoder;
    }

    /**
     * Inserta los usuarios de prueba si no hay ninguno.
     *
     * @param args argumentos de arranque (no se usan)
     */
    @Override
    public void run(String... args) {
        if (repository.count() == 0) {
            repository.save(new Usuario("admin", encoder.encode("admin123"), "ADMIN"));
            repository.save(new Usuario("user", encoder.encode("user123"), "USER"));
        }
    }
}