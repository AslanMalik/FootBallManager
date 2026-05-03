package kz.system.footballmanager.controller;

import jakarta.validation.Valid;
import kz.system.footballmanager.dto.PlayerDTO;
import kz.system.footballmanager.dto.PlayerFilterDTO;
import kz.system.footballmanager.service.ClubService;
import kz.system.footballmanager.service.PlayerService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
@RequestMapping("/players")
public class PlayerController {

    private static final List<String> POSITIONS =
            List.of("Goalkeeper", "Defender", "Midfielder", "Forward");

    private final PlayerService playerService;
    private final ClubService clubService;

    public PlayerController(PlayerService playerService, ClubService clubService) {
        this.playerService = playerService;
        this.clubService = clubService;
    }

    @GetMapping
    public String list(@ModelAttribute PlayerFilterDTO filter,
                       @RequestParam(defaultValue = "0") int page,
                       @RequestParam(defaultValue = "10") int size,
                       Model model) {
        var pageable = PageRequest.of(page, size, Sort.by("lastName").ascending());
        model.addAttribute("players", playerService.findAll(filter, pageable));
        model.addAttribute("filter", filter);
        model.addAttribute("clubs", clubService.findAll());
        model.addAttribute("positions", POSITIONS);
        model.addAttribute("currentPage", page);
        model.addAttribute("pageSize", size);
        return "players/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("player", playerService.findById(id));
        return "players/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("player", new PlayerDTO());
        model.addAttribute("clubs", clubService.findAll());
        model.addAttribute("positions", POSITIONS);
        model.addAttribute("isNew", true);
        return "players/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("player") PlayerDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("clubs", clubService.findAll());
            model.addAttribute("positions", POSITIONS);
            model.addAttribute("isNew", true);
            return "players/form";
        }
        playerService.save(dto);
        redirectAttributes.addFlashAttribute("success", "Player created successfully.");
        return "redirect:/players";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("player", playerService.findById(id));
        model.addAttribute("clubs", clubService.findAll());
        model.addAttribute("positions", POSITIONS);
        model.addAttribute("isNew", false);
        return "players/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("player") PlayerDTO dto,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("clubs", clubService.findAll());
            model.addAttribute("positions", POSITIONS);
            model.addAttribute("isNew", false);
            return "players/form";
        }
        playerService.update(id, dto);
        redirectAttributes.addFlashAttribute("success", "Player updated successfully.");
        return "redirect:/players/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        playerService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Player deleted.");
        return "redirect:/players";
    }
}
