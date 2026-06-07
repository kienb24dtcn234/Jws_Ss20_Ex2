package re.jws_ss20_ex02.config;

import lombok.RequiredArgsConstructor;
import org.springframework.boot. CommandLineRunner;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import re.jws_ss20_ex02.entity.Account;
import re.jws_ss20_ex02.entity.Artwork;
import re.jws_ss20_ex02.entity.Role;
import re.jws_ss20_ex02.repository.AccountRepository;
import re.jws_ss20_ex02.repository.ArtworkRepository;
import re.jws_ss20_ex02.repository.RoleRepository;
import java.util.Set;

@Component
@RequiredArgsConstructor
public class DataLoader implements CommandLineRunner {

    private final RoleRepository roleRepository;
    private final AccountRepository accountRepository;
    private final ArtworkRepository artworkRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public void run(String... args) {
        if (roleRepository.count() > 0) return;

        Role admin = roleRepository.save(Role.builder().roleName("ROLE_ADMIN").build());
        Role artist = roleRepository.save(Role.builder().roleName("ROLE_ARTIST").build());

        Account adminAcc = accountRepository.save(Account.builder()
                .username("curator")
                .password(passwordEncoder.encode("123456"))
                .active(true)
                .roles(Set.of(admin))
                .build());

        Account artist1 = accountRepository.save(Account.builder()
                .username("picasso")
                .password(passwordEncoder.encode("123456"))
                .active(true)
                .roles(Set.of(artist))
                .build());

        Account artist2 = accountRepository.save(Account.builder()
                .username("vangogh")
                .password(passwordEncoder.encode("123456"))
                .active(true)
                .roles(Set.of(artist))
                .build());

        artworkRepository.save(Artwork.builder()
                .title("Starry Night").description("Oil on canvas").published(true).owner(artist2).build());
        artworkRepository.save(Artwork.builder()
                .title("Sunflowers").description("Still life").published(true).owner(artist2).build());
        artworkRepository.save(Artwork.builder()
                .title("Bedroom in Arles").description("Draft - not published").published(false).owner(artist2).build());
        artworkRepository.save(Artwork.builder()
                .title("Guernica").description("Anti-war painting").published(true).owner(artist1).build());
        artworkRepository.save(Artwork.builder()
                .title("Les Demoiselles").description("Work in progress").published(false).owner(artist1).build());
    }
}
