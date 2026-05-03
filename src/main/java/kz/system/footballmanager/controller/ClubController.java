package kz.system.footballmanager.controller;

import jakarta.validation.Valid;
import kz.system.footballmanager.dto.ClubDTO;
import kz.system.footballmanager.service.ClubService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/clubs")
public class ClubController {

    private final ClubService clubService;

    public ClubController(ClubService clubService) {
        this.clubService = clubService;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("clubs", clubService.findAll());
        return "clubs/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("club", clubService.findById(id));
        return "clubs/detail";
    }

    @GetMapping("/new")
    public String createForm(Model model) {
        model.addAttribute("club", new ClubDTO());
        model.addAttribute("isNew", true);
        return "clubs/form";
    }

    @PostMapping("/new")
    public String create(@Valid @ModelAttribute("club") ClubDTO dto,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clubs/form";
        }
        clubService.save(dto);
        redirectAttributes.addFlashAttribute("success", "Club created successfully.");
        return "redirect:/clubs";
    }

    @GetMapping("/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        model.addAttribute("club", clubService.findById(id));
        model.addAttribute("isNew", false);
        return "clubs/form";
    }

    @PostMapping("/{id}/edit")
    public String update(@PathVariable Long id,
                         @Valid @ModelAttribute("club") ClubDTO dto,
                         BindingResult result,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            return "clubs/form";
        }
        clubService.update(id, dto);
        redirectAttributes.addFlashAttribute("success", "Club updated successfully.");
        return "redirect:/clubs/" + id;
    }

    @PostMapping("/{id}/delete")
    public String delete(@PathVariable Long id, RedirectAttributes redirectAttributes) {
        clubService.delete(id);
        redirectAttributes.addFlashAttribute("success", "Club deleted.");
        return "redirect:/clubs";
    }
}
