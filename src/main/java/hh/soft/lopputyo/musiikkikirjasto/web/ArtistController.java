package hh.soft.lopputyo.musiikkikirjasto.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import hh.soft.lopputyo.musiikkikirjasto.domain.Artist;
import hh.soft.lopputyo.musiikkikirjasto.domain.ArtistRepository;

@Controller
public class ArtistController {

    private final ArtistRepository artistRepository;

    public ArtistController(ArtistRepository artistRepository) {
        this.artistRepository = artistRepository;
    }

    @GetMapping("/artistlist")
    public String artistList(Model model) {
        model.addAttribute("artists", artistRepository.findAll());
        return "artistlist";
    }

    @GetMapping("/addartist")
    public String addArtistForm(Model model) {
        model.addAttribute("artist", new Artist());
        return "addartist";
    }

    @PostMapping("/saveartist")
    public String saveArtist(@ModelAttribute Artist artist) {
        artistRepository.save(artist);
        return "redirect:/artistlist";
    }
}