package hh.soft.lopputyo.musiikkikirjasto;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import hh.soft.lopputyo.musiikkikirjasto.domain.AppUser;
import hh.soft.lopputyo.musiikkikirjasto.domain.AppUserRepository;
import hh.soft.lopputyo.musiikkikirjasto.domain.Artist;
import hh.soft.lopputyo.musiikkikirjasto.domain.ArtistRepository;
import hh.soft.lopputyo.musiikkikirjasto.domain.Genre;
import hh.soft.lopputyo.musiikkikirjasto.domain.GenreRepository;
import hh.soft.lopputyo.musiikkikirjasto.domain.Song;
import hh.soft.lopputyo.musiikkikirjasto.domain.SongRepository;

@SpringBootApplication
public class MusiikkikirjastoApplication {

	public static void main(String[] args) {
		SpringApplication.run(MusiikkikirjastoApplication.class, args);
	}

	@Bean
	public CommandLineRunner demo(SongRepository songRepository, GenreRepository genreRepository,
			ArtistRepository artistRepository,
			AppUserRepository appUserRepository, PasswordEncoder passwordEncoder) {
		return (args) -> {
			if (appUserRepository.findByUsername("user").isEmpty()) {
				appUserRepository
						.save(new AppUser("user", passwordEncoder.encode("user"), "user@musiikkikirjasto.local",
								"USER"));
			}

			if (appUserRepository.findByUsername("admin").isEmpty()) {
				appUserRepository.save(
						new AppUser("admin", passwordEncoder.encode("admin"), "admin@musiikkikirjasto.local", "ADMIN"));
			}

			if (genreRepository.count() == 0) {
				Genre suomipop = genreRepository.save(new Genre("suomipop"));
				Genre pop = genreRepository.save(new Genre("pop"));
				Genre schlager = genreRepository.save(new Genre("schlager"));

				Artist sanni = artistRepository.save(new Artist("Sanni"));
				Artist kaarija = artistRepository.save(new Artist("Käärijä"));
				Artist anttiTuisku = artistRepository.save(new Artist("Antti Tuisku"));
				Artist erikaVikman = artistRepository.save(new Artist("Erika Vikman"));

				songRepository.save(new Song("Kesken", sanni, 2023, "Sannin kova paluu hitti!", "admin", pop));
				songRepository.save(new Song("Cha Cha Cha", kaarija, 2022, "Hyvä live-biisi, sai globaalisti huomiota.",
						"user", pop));
				songRepository.save(new Song("Bisnes", anttiTuisku, 2019,
						"Vahvaa Tuiskun tyyliä, mutta yllätyksellinen!", "user", suomipop));
				songRepository.save(new Song("Ich komme", erikaVikman, 2023,
						"Kärjessä edelleen... Euroviisu biisit toimii aina!", "admin", schlager));
			}
		};
	}

}
