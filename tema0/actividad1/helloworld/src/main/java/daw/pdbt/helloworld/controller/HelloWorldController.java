package daw.pdbt.helloworld.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HelloWorldController {
    @GetMapping("/helloworld")
    public String greeting(@RequestParam(required = false) String name1,@RequestParam(required = false) String name2, Model
            model) {
        model.addAttribute("message", "Hola " + name1 + ".\n Hola " + name2);
        return "helloworld";
    }
}
