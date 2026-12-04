
package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.CharacterDTO;
import daw2.dwes.morty1.dto.CharacterSearchDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.EpisodeService;
import daw2.dwes.morty1.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/characters")
public class CharacterController {

    private final CharacterService service;
    private final LocationService locationService;
    private final EpisodeService episodeService;

    public CharacterController(
            CharacterService service,
            LocationService locationService,
            EpisodeService episodeService) {
        this.service = service;
        this.locationService = locationService;
        this.episodeService = episodeService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("searchDTO", new CharacterSearchDTO());
        model.addAttribute("characters", service.findAll());
        model.addAttribute("episodes", episodeService.findAll());
        return "characters/list";
    }

    @PostMapping
    public String search(
            @ModelAttribute("searchDTO") CharacterSearchDTO searchDTO,
            Model model) {
        model.addAttribute("characters", service.search(searchDTO));
        model.addAttribute("episodes", episodeService.findAll());
        return "characters/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("character", service.findById(id));
        return "characters/detail";
    }

    @GetMapping("/delete/{id}")
    public String deleteCharacter(@PathVariable Long id) {
        service.deleteC(id);
        return "redirect:/characters";
    }

    @GetMapping("/Create")
    public String createC(Model model) {
        model.addAttribute("characterDTO", new CharacterDTO());
        loadFormData(model);
        return "characters/formulario";
    }

    @PostMapping("/Create")
    public String saveC(
            @Valid @ModelAttribute("characterDTO") CharacterDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            loadFormData(model);
            return "characters/formulario";
        }

        Character character = new Character();
        updateCharacter(character, dto);

        service.save(character);

        return "redirect:/characters";
    }

    @GetMapping("/edit/{id}")
    public String editC(@PathVariable Long id, Model model) {
        Character character = service.findById(id);

        if (character == null) {
            return "redirect:/characters";
        }

        CharacterDTO dto = new CharacterDTO();
        dto.setId(character.getId());
        dto.setName(character.getName());
        dto.setStatus(character.getStatus());
        dto.setSpecies(character.getSpecies());
        dto.setType(character.getType());
        dto.setGender(character.getGender());
        dto.setWeight(character.getWeight());
        dto.setHeight(character.getHeight());

        if (character.getLocation() != null) {
            dto.setLocationId(character.getLocation().getId());
        }

        if (character.getEpisodes() != null) {
            dto.setEpisodeIds(
                    character.getEpisodes().stream()
                            .map(Episode::getId)
                            .toList()
            );
        }

        model.addAttribute("characterDTO", dto);
        loadFormData(model);

        return "characters/formulario";
    }

    @PostMapping("/edit/{id}")
    public String updateC(
            @PathVariable Long id,
            @Valid @ModelAttribute("characterDTO") CharacterDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            dto.setId(id);
            loadFormData(model);
            return "characters/formulario";
        }

        Character character = service.findById(id);

        if (character == null) {
            return "redirect:/characters";
        }

        updateCharacter(character, dto);
        service.save(character);

        return "redirect:/characters";
    }

    @GetMapping("/characters")
    public String listCharacters(Model model) {
        model.addAttribute("searchDTO", new CharacterSearchDTO());
        model.addAttribute("characters", service.getCharactersTallerThan170());
        model.addAttribute("episodes", episodeService.findAll());
        return "characters/list";
    }

    private void updateCharacter(Character character, CharacterDTO dto) {
        character.setName(dto.getName());
        character.setStatus(dto.getStatus());
        character.setSpecies(dto.getSpecies());
        character.setType(dto.getType());
        character.setGender(dto.getGender());
        character.setWeight(dto.getWeight());
        character.setHeight(dto.getHeight());

        Location location = locationService.findById(dto.getLocationId());
        character.setLocation(location);

        List<Episode> episodes = dto.getEpisodeIds()
                .stream()
                .map(episodeService::findById)
                .toList();

        character.setEpisodes(episodes);
    }

    private void loadFormData(Model model) {
        model.addAttribute("locations", locationService.findAll());
        model.addAttribute("episodes", episodeService.findAll());
    }
}
