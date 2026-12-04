
package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.LocationDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.LocationService;
import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/locations")
public class LocationController {

    private final LocationService service;
    private final CharacterService characterService;

    public LocationController(
            LocationService service,
            CharacterService characterService) {
        this.service = service;
        this.characterService = characterService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("locations", service.findAll());
        return "locations/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Location location = service.findById(id);

        if (location == null) {
            return "redirect:/locations";
        }

        model.addAttribute("location", location);
        return "locations/detail";
    }

    @GetMapping("/Create")
    public String create(Model model) {
        model.addAttribute("locationDTO", new LocationDTO());
        loadFormData(model);
        return "locations/formulario";
    }

    @PostMapping("/Create")
    public String save(
            @Valid @ModelAttribute("locationDTO") LocationDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            loadFormData(model);
            return "locations/formulario";
        }

        Location location = new Location();
        updateLocation(location, dto);

        service.NSaveL(location);

        updateCharacters(location, dto);

        return "redirect:/locations";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        Location location = service.findById(id);

        if (location == null) {
            return "redirect:/locations";
        }

        LocationDTO dto = new LocationDTO();
        dto.setId(location.getId());
        dto.setName(location.getName());
        dto.setType(location.getType());
        dto.setDimension(location.getDimension());

        if (location.getResidents() != null) {
            dto.setResidentIds(
                    location.getResidents().stream()
                            .map(Character::getId)
                            .toList()
            );
        }

        if (location.getOriginResidents() != null) {
            dto.setOriginResidentIds(
                    location.getOriginResidents().stream()
                            .map(Character::getId)
                            .toList()
            );
        }

        model.addAttribute("locationDTO", dto);
        loadFormData(model);

        return "locations/formulario";
    }

    @PostMapping("/edit/{id}")
    public String update(
            @PathVariable Long id,
            @Valid @ModelAttribute("locationDTO") LocationDTO dto,
            BindingResult result,
            Model model) {

        if (result.hasErrors()) {
            dto.setId(id);
            loadFormData(model);
            return "locations/formulario";
        }

        Location location = service.findById(id);

        if (location == null) {
            return "redirect:/locations";
        }

        updateLocation(location, dto);
        service.NSaveL(location);

        updateCharacters(location, dto);

        return "redirect:/locations";
    }

    @GetMapping("/locations")
    public String listLocations(Model model) {
        model.addAttribute("locations", service.getLocationsWithHumans());
        return "locations/list";
    }

    private void updateLocation(Location location, LocationDTO dto) {
        location.setName(dto.getName());
        location.setType(dto.getType());
        location.setDimension(dto.getDimension());
    }

    private void updateCharacters(Location location, LocationDTO dto) {
        List<Long> residentIds = dto.getResidentIds() == null
                ? List.of()
                : dto.getResidentIds();

        List<Long> originResidentIds = dto.getOriginResidentIds() == null
                ? List.of()
                : dto.getOriginResidentIds();

        List<Character> characters = characterService.findAll();

        for (Character character : characters) {

            if (residentIds.contains(character.getId())) {
                character.setLocation(location);
            } else if (character.getLocation() != null
                    && character.getLocation().getId().equals(location.getId())) {
                character.setLocation(null);
            }

            if (originResidentIds.contains(character.getId())) {
                character.setOrigin(location);
            } else if (character.getOrigin() != null
                    && character.getOrigin().getId().equals(location.getId())) {
                character.setOrigin(null);
            }

            characterService.save(character);
        }
    }

    private void loadFormData(Model model) {
        model.addAttribute("characters", characterService.findAll());
    }
}
