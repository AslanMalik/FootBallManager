package kz.system.footballmanager.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import kz.system.footballmanager.dto.ClubDTO;
import kz.system.footballmanager.service.ClubService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clubs")
@Tag(name = "Clubs", description = "Club management API")
public class ClubRestController {

    private final ClubService clubService;

    public ClubRestController(ClubService clubService) {
        this.clubService = clubService;
    }

    @GetMapping
    @Operation(summary = "Get all clubs")
    public List<ClubDTO> getAll() {
        return clubService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get club by ID")
    public ResponseEntity<ClubDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(clubService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create a new club")
    public ResponseEntity<ClubDTO> create(@Valid @RequestBody ClubDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clubService.save(dto));
    }

    @PutMapping("/{id}")
    @Operation(summary = "Update a club")
    public ResponseEntity<ClubDTO> update(@PathVariable Long id,
                                          @Valid @RequestBody ClubDTO dto) {
        return ResponseEntity.ok(clubService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a club")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        clubService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
