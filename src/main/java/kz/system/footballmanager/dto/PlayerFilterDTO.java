package kz.system.footballmanager.dto;

import lombok.Data;

@Data
public class PlayerFilterDTO {
    private String position;
    private Long clubId;
    private String nationality;
}
