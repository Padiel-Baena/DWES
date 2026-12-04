package daw2.dwes.morty1.controller;

import daw2.dwes.morty1.model.Episode;
import daw2.dwes.morty1.service.EpisodeService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/episodes")
public class EpisodeController {
    private final EpisodeService service;

    public EpisodeController(EpisodeService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("episodes", service.findAll());
        return "episodes/list";
    }

    @GetMapping("/{id}")
    public String detail(@PathVariable Long id, Model model) {
        model.addAttribute("episode", service.findById(id));
        return "episodes/detail";
    }

    @GetMapping("episodes/create")
    public String saveEpisode(@ModelAttribute Episode episode) {
        service.saveE(episode);
        return "redirect:/episodes";
    }

    @GetMapping("/episodes")
    public String listEpisodes(Model model) {
        model.addAttribute("episodes", service.getEpisodesAfter2015());
        return "episodes/list";
    }

    @GetMapping("/episodes/count")
    public String showTotalEpisodes(Model model) {
        model.addAttribute("totalEpisodes", service.getTotalEpisodes());
        return "episodes/count"; // Nueva vista
    }

}