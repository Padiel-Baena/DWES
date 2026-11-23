package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.service.CharacterService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import daw2.dwes.morty1.model.Character;


@Controller
@RequestMapping("/characters")
public class CharacterController {
    private final CharacterService service;

    public CharacterController(CharacterService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("characters", service.findAll());
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/detail";
    }

    @GetMapping("/delete/{id}")
    public String deleteCharacter(@PathVariable Long id){
        service.deleteC(id);
        return "redirect:/characters";
    }

    @GetMapping("/create")
    public String createC() {
        service.nuevoCL();
        return "redirect:/characters";
    }

    @GetMapping("/Create")
    public String CreateC(Model model){
        model.addAttribute("character", new Character());
        return "characters/formulario";
    }

    @PostMapping("/Create")
    public String SaveC(@ModelAttribute Character character) {
        service.save(character);
        return "redirect:/characters";
    }
    @GetMapping("/characters")
    public String listCharacters(Model model) {
        model.addAttribute("characters", service.getCharactersTallerThan170());
        return "characters/list";
    }
    @GetMapping("/edit/{id}")
    public String editC(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/formulario";
    }
}

