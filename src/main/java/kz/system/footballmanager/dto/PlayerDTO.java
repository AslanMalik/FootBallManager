package kz.system.footballmanager.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class PlayerDTO {
    private Long id;

    @NotBlank(message = "First name is required")
    private String firstName;

    @NotBlank(message = "Last name is required")
    private String lastName;

    private String position;

    @Min(value = 1, message = "Age must be positive")
    private int age;

    private String nationality;
    private double marketValue;

    private Long clubId;
    private String clubName;
}
