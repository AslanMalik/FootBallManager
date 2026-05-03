package kz.system.footballmanager.controller;

import kz.system.footballmanager.dto.TransferDTO;
import kz.system.footballmanager.service.ClubService;
import kz.system.footballmanager.service.PlayerService;
import kz.system.footballmanager.service.TransferService;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/transfers")
public class TransferController {

    private final TransferService transferService;
    private final ClubService clubService;
    private final PlayerService playerService;

    public TransferController(TransferService transferService,
                              ClubService clubService,
                              PlayerService playerService) {
        this.transferService = transferService;
        this.clubService = clubService;
        this.playerService = playerService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("transfers", transferService.findAll());
        return "transfers/list";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("transfer", new TransferDTO());
        model.addAttribute("clubs", clubService.findAll());
        var allPlayers = playerService.findAll(new kz.system.footballmanager.dto.PlayerFilterDTO(),
                PageRequest.of(0, 1000));
        model.addAttribute("players", allPlayers.getContent());
        return "transfers/form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute("transfer") TransferDTO dto,
                         RedirectAttributes redirectAttributes) {
        try {
            transferService.save(dto);
            redirectAttributes.addFlashAttribute("success", "Transfer recorded. Player club updated.");
        } catch (RuntimeException e) {
            redirectAttributes.addFlashAttribute("error", e.getMessage());
        }
        return "redirect:/transfers";
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        transferService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Transfer deleted.");
        return "redirect:/transfers";
    }
}
