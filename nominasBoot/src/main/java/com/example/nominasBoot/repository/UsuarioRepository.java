package com.example.nominasBoot.repository;

import com.example.nominasBoot.modelo.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * Repositorio de acceso a datos de los usuarios de la aplicación.
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
public interface UsuarioRepository extends JpaRepository<Usuario, String> {
}