package com.example.nominasBoot.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Controlador que muestra la página de inicio de sesión.
 *
 * @author Juan Miguel Silva Martín
 * @version 3.0
 */
@Controller
public class LoginController {

    /**
     * Muestra el formulario de login.
     *
     * @return nombre de la vista {@code login}
     */
    @GetMapping("/login")
    public String login() {
        return "login";
    }
}