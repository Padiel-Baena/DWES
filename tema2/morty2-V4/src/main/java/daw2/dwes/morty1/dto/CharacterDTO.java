package daw2.dwes.morty1.dto;

import daw2.dwes.morty1.model.Gender;
import jakarta.validation.constraints.*;

import java.util.List;

public class CharacterDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El estado no puede estar vacío")
    private String status;

    @NotBlank(message = "La especie no puede estar vacía")
    private String species;

    @NotBlank(message = "El tipo no puede estar vacío")
    private String type;

    @NotNull(message = "Debes seleccionar un género")
    private Gender gender;

    @NotNull(message = "El peso es obligatorio")
    @DecimalMin(value = "0.0", inclusive = false, message = "El peso debe ser mayor que 0")
    @DecimalMax(value = "999999.99", message = "El peso debe ser menor que 1000000")
    private Float weight;

    @NotNull(message = "La altura es obligatoria")
    @DecimalMin(value = "0.0", inclusive = false, message = "La altura debe ser mayor que 0")
    @DecimalMax(value = "999999.99", message = "La altura debe ser menor que 1000000")
    private Float height;

    @NotNull(message = "Debes seleccionar una localización")
    @Positive(message = "El ID de la localización debe ser positivo")
    private Long locationId;

    @NotEmpty(message = "Debes seleccionar al menos un episodio")
    private List<Long> episodeIds;


    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getSpecies() {
        return species;
    }

    public void setSpecies(String species) {
        this.species = species;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Float getWeight() {
        return weight;
    }

    public void setWeight(Float weight) {
        this.weight = weight;
    }

    public Float getHeight() {
        return height;
    }

    public void setHeight(Float height) {
        this.height = height;
    }

    public Long getLocationId() {
        return locationId;
    }

    public void setLocationId(Long locationId) {
        this.locationId = locationId;
    }

    public List<Long> getEpisodeIds() {
        return episodeIds;
    }

    public void setEpisodeIds(List<Long> episodeIds) {
        this.episodeIds = episodeIds;
    }

}