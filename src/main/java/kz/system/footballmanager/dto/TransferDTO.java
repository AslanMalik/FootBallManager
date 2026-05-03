package kz.system.footballmanager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class TransferDTO {
    private Long id;

    private Long playerId;
    private String playerFirstName;
    private String playerLastName;

    private Long fromClubId;
    private String fromClubName;

    private Long toClubId;
    private String toClubName;

    private double fee;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate transferDate;
}
