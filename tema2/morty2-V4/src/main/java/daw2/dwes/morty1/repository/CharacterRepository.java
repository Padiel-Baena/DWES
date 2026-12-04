package daw2.dwes.morty1.repository;

import daw2.dwes.morty1.model.Character;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, Long> {

    @Query("SELECT c FROM Character c WHERE c.height > :height")
    List<Character> findTallCharacters(@Param("height") Double height);

    @Query("SELECT c.name as characterName, c.location.name as locationName, SIZE(c.episodes) as episodeCount FROM Character c")
    List<CharacterStats> getCharacterEpisodeStats();

    @Query("SELECT c FROM Character c WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%'))")
    List<Character> searchByName(@Param("name") String name);

    @Query("SELECT c FROM Character c JOIN c.location l WHERE LOWER(l.name) LIKE LOWER(CONCAT('%', :locationName, '%'))")
    List<Character> searchByLocationName(@Param("locationName") String locationName);

    @Query("SELECT c FROM Character c JOIN c.location l WHERE LOWER(c.name) LIKE LOWER(CONCAT('%', :name, '%')) AND LOWER(l.name) LIKE LOWER(CONCAT('%', :locationName, '%'))")
    List<Character> searchByNameAndLocationName(@Param("name") String name, @Param("locationName") String locationName);

    @Query("SELECT DISTINCT c FROM Character c JOIN c.episodes e WHERE e.id = :episodeId")
    List<Character> searchByEpisodeId(@Param("episodeId") Long episodeId);
}