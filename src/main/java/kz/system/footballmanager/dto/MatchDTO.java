package kz.system.footballmanager.dto;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.Data;
import org.springframework.format.annotation.DateTimeFormat;

import java.time.LocalDate;

@Data
public class MatchDTO {
    private Long id;

    private Long homeClubId;
    private String homeClubName;

    private Long awayClubId;
    private String awayClubName;

    private int homeScore;
    private int awayScore;

    @DateTimeFormat(pattern = "yyyy-MM-dd")
    @JsonFormat(pattern = "yyyy-MM-dd")
    private LocalDate matchDate;

    private String stadium;
}
