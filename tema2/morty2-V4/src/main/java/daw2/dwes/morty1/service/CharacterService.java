package daw2.dwes.morty1.service;


import daw2.dwes.morty1.dto.CharacterSearchDTO;
import daw2.dwes.morty1.repository.CharacterRepository;
import daw2.dwes.morty1.model.Character;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository) {
        this.repository = repository;
    }

    public List<Character> findAll() {
        return repository.findAll();
    }

    public void deleteC(Long id) {
        repository.deleteById(id);
    }

    @org.springframework.beans.factory.annotation.Autowired
    private daw2.dwes.morty1.repository.LocationRepository locationRepository;


    public void nuevoCL() {


        daw2.dwes.morty1.model.Location nuevaUbicacion = new daw2.dwes.morty1.model.Location();
        nuevaUbicacion.setName("Planeta Tierra 2.0");
        nuevaUbicacion.setDimension("Dimensión C-138");
        locationRepository.save(nuevaUbicacion);


        daw2.dwes.morty1.model.Character nuevoPersonaje = new daw2.dwes.morty1.model.Character();
        nuevoPersonaje.setName("Morty Malvado Clon");
        nuevoPersonaje.setStatus("Alive");
        nuevoPersonaje.setSpecies("Human");


        nuevoPersonaje.setLocation(nuevaUbicacion);


        repository.save(nuevoPersonaje);
    }

        public List<Character> getCharactersTallerThan170 () {
            return repository.findTallCharacters(1.70);
        }

        public Character findById (Long id){
            return repository.findById(id).orElse(null);
        }


    public void save(Character character) {
        repository.save(character);
    }

    @Transactional(readOnly = true)
    public List<Character> search(CharacterSearchDTO searchDTO) {
        if (searchDTO == null) {
            return repository.findAll();
        }

        String name = normalize(searchDTO.getName());
        String locationName = normalize(searchDTO.getLocationName());
        Long episodeId = searchDTO.getEpisodeId();

        List<Character> results;
        if (name != null && locationName != null) {
            results = repository.searchByNameAndLocationName(name, locationName);
        } else if (name != null) {
            results = repository.searchByName(name);
        } else if (locationName != null) {
            results = repository.searchByLocationName(locationName);
        } else if (episodeId != null) {
            return repository.searchByEpisodeId(episodeId);
        } else {
            return repository.findAll();
        }

        if (episodeId == null) {
            return results;
        }

        return results.stream()
                .filter(c -> c.getEpisodes() != null && c.getEpisodes().stream()
                        .anyMatch(e -> episodeId.equals(e.getId())))
                .toList();
    }

    private String normalize(String value) {
        if (value == null) {
            return null;
        }
        String trimmed = value.trim();
        return trimmed.isEmpty() ? null : trimmed;
    }
}

