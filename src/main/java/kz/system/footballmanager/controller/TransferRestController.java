package kz.system.footballmanager.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import kz.system.footballmanager.dto.TransferDTO;
import kz.system.footballmanager.service.TransferService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transfers")
@Tag(name = "Transfers", description = "Transfer management API")
public class TransferRestController {

    private final TransferService transferService;

    public TransferRestController(TransferService transferService) {
        this.transferService = transferService;
    }

    @GetMapping
    @Operation(summary = "Get all transfers")
    public List<TransferDTO> getAll() {
        return transferService.findAll();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get transfer by ID")
    public ResponseEntity<TransferDTO> getById(@PathVariable Long id) {
        return ResponseEntity.ok(transferService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Create a transfer (also updates player's club)")
    public ResponseEntity<TransferDTO> create(@RequestBody TransferDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(transferService.save(dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Delete a transfer record")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        transferService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
