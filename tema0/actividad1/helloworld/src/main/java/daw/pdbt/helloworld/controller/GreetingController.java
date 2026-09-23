package daw.pdbt.helloworld.controller;

import daw.pdbt.helloworld.model.User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.ArrayList;
import java.util.List;

@Controller
public class GreetingController {
    // Cuando accedamos a esta URL, accederemos a este controlador http://127.0.0.1:8080/info

    @GetMapping("/greeting")
    public String userGreeting(Model model) { // Nombre del controlador
        model.addAttribute("message", "¡Bienvenido!"); // Envíamos un String message a la plantilla
        List<User> users = new ArrayList<>();
        users.add(new User("Padiel", "padiel@gmail.com"));
         // Accedemos al modelo para crear un objeto
        model.addAttribute("users", users); // Envíamos un objeto a la plantilla
        return "user-greeting"; // Plantilla que utilizará este controlador
    }
}