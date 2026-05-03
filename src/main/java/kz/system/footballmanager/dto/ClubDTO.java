package kz.system.footballmanager.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClubDTO {
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    private String city;
    private String country;
    private int foundedYear;
    private String logoUrl;
}
