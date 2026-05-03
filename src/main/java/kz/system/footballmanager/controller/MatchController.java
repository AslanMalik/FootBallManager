package kz.system.footballmanager.controller;

import kz.system.footballmanager.dto.MatchDTO;
import kz.system.footballmanager.service.ClubService;
import kz.system.footballmanager.service.MatchService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/matches")
public class MatchController {

    private final MatchService matchService;
    private final ClubService clubService;

    public MatchController(MatchService matchService, ClubService clubService) {
        this.matchService = matchService;
        this.clubService = clubService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("matches", matchService.findAll());
        return "matches/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("match", matchService.findById(id));
        return "matches/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("match", new MatchDTO());
        model.addAttribute("clubs", clubService.findAll());
        model.addAttribute("isNew", true);
        return "matches/form";
    }

    @PostMapping("/new")
    public String create(@ModelAttribute("match") MatchDTO dto,
                         RedirectAttributes redirectAttributes) {
        matchService.save(dto);
        redirectAttributes.addFlashAttribute("success", "Match created successfully.");
        return "redirect:/matches";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("match", matchService.findById(id));
        model.addAttribute("clubs", clubService.findAll());
        model.addAttribute("isNew", false);
        return "matches/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @ModelAttribute("match") MatchDTO dto,
                         RedirectAttributes redirectAttributes) {
        matchService.update(id, dto);
        redirectAttributes.addFlashAttribute("success", "Match updated successfully.");
        return "redirect:/matches/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        matchService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Match deleted.");
        return "redirect:/matches";
    }
}
