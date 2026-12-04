package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.dto.CharacterSearchDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.model.Location;
import daw2.dwes.morty1.service.CharacterService;
import daw2.dwes.morty1.service.EpisodeService;
import daw2.dwes.morty1.service.LocationService;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentCaptor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(CharacterController.class)
class CharacterControllerSearchTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private CharacterService characterService;

    @MockitoBean
    private LocationService locationService;

    @MockitoBean
    private EpisodeService episodeService;

    @Test
    void getCharactersShowsListAndSearchForm() throws Exception {
        Location loc = new Location();
        loc.setName("Planeta A");

        Character rick = new Character();
        rick.setId(1L);
        rick.setName("Rick Sanchez");
        rick.setStatus("Alive");
        rick.setSpecies("Human");
        rick.setLocation(loc);

        Episode pilot = new Episode();
        pilot.setId(10L);
        pilot.setName("Pilot");

        when(characterService.findAll()).thenReturn(List.of(rick));
        when(episodeService.findAll()).thenReturn(List.of(pilot));

        mockMvc.perform(get("/characters"))
                .andExpect(status().isOk())
                .andExpect(view().name("characters/list"))
                .andExpect(model().attributeExists("searchDTO", "characters", "episodes"))
                .andExpect(content().string(containsString("name=\"name\"")))
                .andExpect(content().string(containsString("name=\"locationName\"")))
                .andExpect(content().string(containsString("name=\"episodeId\"")))
                .andExpect(content().string(containsString("Rick Sanchez")))
                .andExpect(content().string(containsString("Planeta A")));
    }

    @Test
    void postCharactersFiltersBySearchDto() throws Exception {
        Location loc = new Location();
        loc.setName("Planeta B");

        Character morty = new Character();
        morty.setId(2L);
        morty.setName("Morty Smith");
        morty.setStatus("Alive");
        morty.setSpecies("Human");
        morty.setLocation(loc);

        when(characterService.search(any(CharacterSearchDTO.class))).thenReturn(List.of(morty));
        when(episodeService.findAll()).thenReturn(List.of());

        mockMvc.perform(post("/characters")
                        .param("name", "Mor")
                        .param("locationName", "Pla")
                        .param("episodeId", "3"))
                .andExpect(status().isOk())
                .andExpect(view().name("characters/list"))
                .andExpect(content().string(containsString("Morty Smith")))
                .andExpect(content().string(containsString("Planeta B")));

        ArgumentCaptor<CharacterSearchDTO> captor = ArgumentCaptor.forClass(CharacterSearchDTO.class);
        verify(characterService).search(captor.capture());
        assertEquals("Mor", captor.getValue().getName());
        assertEquals("Pla", captor.getValue().getLocationName());
        assertEquals(3L, captor.getValue().getEpisodeId());
    }
}
