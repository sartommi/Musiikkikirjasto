package hh.soft.lopputyo.musiikkikirjasto.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

import hh.soft.lopputyo.musiikkikirjasto.domain.ArtistRepository;
import hh.soft.lopputyo.musiikkikirjasto.domain.GenreRepository;
import hh.soft.lopputyo.musiikkikirjasto.domain.Song;
import hh.soft.lopputyo.musiikkikirjasto.domain.SongRepository;
import org.springframework.security.core.Authentication;

@Controller
public class SongController {

    private final SongRepository songRepository;
    private final GenreRepository genreRepository;
    private final ArtistRepository artistRepository;

    public SongController(SongRepository songRepository, GenreRepository genreRepository,
            ArtistRepository artistRepository) {
        this.songRepository = songRepository;
        this.genreRepository = genreRepository;
        this.artistRepository = artistRepository;
    }

    @GetMapping("/")
    public String root() {
        return "redirect:/index";
    }

    @GetMapping("/index")
    public String index() {
        return "index";
    }

    @GetMapping("/login")
    public String login() {
        return "login";
    }

    @GetMapping("/songlist")
    public String songList(Model model) {
        model.addAttribute("songs", songRepository.findAll());
        return "songlist";
    }

    @GetMapping("/addsong")
    public String addSongForm(Model model) {
        model.addAttribute("song", new Song());
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("artists", artistRepository.findAll());
        return "addsong";
    }

    @GetMapping("/edit/{id}")
    public String editSong(@PathVariable("id") Long id, Model model) {
        Song song = songRepository.findById(id).orElse(null);
        model.addAttribute("song", song);
        model.addAttribute("genres", genreRepository.findAll());
        model.addAttribute("artists", artistRepository.findAll());
        return "addsong";
    }

    @PostMapping("/savesong")
    public String saveSong(@ModelAttribute Song song, Authentication authentication) {
        if (authentication != null) {
            song.setCommentAuthor(authentication.getName());
        }
        songRepository.save(song);
        return "redirect:/songlist";
    }

    @GetMapping("/delete/{id}")
    public String deleteSong(@PathVariable("id") Long id) {
        songRepository.deleteById(id);
        return "redirect:/songlist";
    }
}