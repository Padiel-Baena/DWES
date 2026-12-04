
package daw2.dwes.morty1.dto;

import jakarta.validation.constraints.NotBlank;

import java.util.List;

public class LocationDTO {

    private Long id;

    @NotBlank(message = "El nombre no puede estar vacío")
    private String name;

    @NotBlank(message = "El tipo no puede estar vacío")
    private String type;

    @NotBlank(message = "La dimensión no puede estar vacía")
    private String dimension;

    private List<Long> residentIds;
    private List<Long> originResidentIds;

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

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public List<Long> getResidentIds() {
        return residentIds;
    }

    public void setResidentIds(List<Long> residentIds) {
        this.residentIds = residentIds;
    }

    public List<Long> getOriginResidentIds() {
        return originResidentIds;
    }

    public void setOriginResidentIds(List<Long> originResidentIds) {
        this.originResidentIds = originResidentIds;
    }
}
