package daw2.dwes.morty1.service;

import daw2.dwes.morty1.dto.CharacterSearchDTO;
import daw2.dwes.morty1.model.Character;
import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.repository.CharacterRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class CharacterServiceTest {

    @Mock
    private CharacterRepository repository;

    @InjectMocks
    private CharacterService service;

    @Test
    void searchWithEmptyFiltersCallsFindAll() {
        Character c = new Character();
        c.setName("Rick");
        when(repository.findAll()).thenReturn(List.of(c));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setName("   ");
        dto.setLocationName("");

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        verify(repository).findAll();
        verifyNoMoreInteractions(repository);
    }

    @Test
    void searchByNameOnlyCallsSearchByName() {
        Character c = new Character();
        c.setName("Morty");
        when(repository.searchByName("Mor")).thenReturn(List.of(c));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setName(" Mor ");

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        verify(repository).searchByName("Mor");
    }

    @Test
    void searchByLocationOnlyCallsSearchByLocationName() {
        Character c = new Character();
        c.setName("Alien");
        when(repository.searchByLocationName("Pla")).thenReturn(List.of(c));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setLocationName("Pla");

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        verify(repository).searchByLocationName("Pla");
    }

    @Test
    void searchByNameAndLocationCallsCombinedQuery() {
        Character c = new Character();
        c.setName("Rick");
        when(repository.searchByNameAndLocationName("Rick", "Pla")).thenReturn(List.of(c));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setName("Rick");
        dto.setLocationName("Pla");

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        verify(repository).searchByNameAndLocationName("Rick", "Pla");
    }

    @Test
    void searchByEpisodeOnlyCallsSearchByEpisodeId() {
        Character c = new Character();
        c.setName("Summer");
        when(repository.searchByEpisodeId(5L)).thenReturn(List.of(c));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setEpisodeId(5L);

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        verify(repository).searchByEpisodeId(5L);
    }

    @Test
    void searchByNameAndEpisodeFiltersByEpisode() {
        Episode ep1 = new Episode();
        ep1.setId(1L);
        Episode ep2 = new Episode();
        ep2.setId(2L);

        Character match = new Character();
        match.setName("Rick Sanchez");
        match.setEpisodes(List.of(ep1, ep2));

        Character noMatch = new Character();
        noMatch.setName("Pickle Rick");
        noMatch.setEpisodes(List.of(ep1));

        when(repository.searchByName("Rick")).thenReturn(List.of(match, noMatch));

        CharacterSearchDTO dto = new CharacterSearchDTO();
        dto.setName("Rick");
        dto.setEpisodeId(2L);

        List<Character> result = service.search(dto);

        assertEquals(1, result.size());
        assertEquals("Rick Sanchez", result.get(0).getName());
    }
}
