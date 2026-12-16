package com.example.nominasBoot.modelo;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * Entidad que representa a un usuario de la aplicación, almacenado en la
 * tabla {@code usuarios}. La contraseña se guarda cifrada con BCrypt.
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
@Entity
@Table(name = "usuarios")
public class Usuario {

    /** Nombre de usuario. Es la clave primaria. */
    @Id
    @Column(name = "username")
    private String username;

    /** Contraseña cifrada (hash BCrypt). */
    @Column(name = "password")
    private String password;

    /** Rol del usuario, sin el prefijo ROLE_ (por ejemplo, ADMIN o USER). */
    @Column(name = "rol")
    private String rol;

    /** Constructor sin argumentos, necesario para JPA. */
    protected Usuario() {
    }

    /**
     * Crea un usuario.
     *
     * @param username nombre de usuario
     * @param password contraseña ya cifrada
     * @param rol rol del usuario
     */
    public Usuario(String username, String password, String rol) {
        this.username = username;
        this.password = password;
        this.rol = rol;
    }

    /** @return nombre de usuario */
    public String getUsername() {
        return username;
    }

    /** @return contraseña cifrada */
    public String getPassword() {
        return password;
    }

    /** @return rol del usuario */
    public String getRol() {
        return rol;
    }
}