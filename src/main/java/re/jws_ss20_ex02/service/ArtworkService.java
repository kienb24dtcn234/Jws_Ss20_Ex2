package re.jws_ss20_ex02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;
import re.jws_ss20_ex02.dto.ArtworkDTO;
import re.jws_ss20_ex02.entity.Artwork;
import re.jws_ss20_ex02.repository.AccountRepository;
import re.jws_ss20_ex02.repository.ArtworkRepository;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ArtworkService {

    private final ArtworkRepository artworkRepository;
    private final AccountRepository accountRepository;

    public List<ArtworkDTO> getArtworks() {
        UserDetails userDetails = (UserDetails) SecurityContextHolder.getContext()
                .getAuthentication().getPrincipal();

        List<String> authorities = userDetails.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());

        List<Artwork> allArtworks = artworkRepository.findAll();

        if (authorities.contains("ROLE_ADMIN")) {
            return allArtworks.stream()
                    .map(this::toDTO)
                    .collect(Collectors.toList());
        }

        Long currentAccountId = accountRepository.findByUsername(userDetails.getUsername())
                .orElseThrow(() -> new RuntimeException("Account not found"))
                .getId();

        return allArtworks.stream()
                .filter(artwork -> artwork.isPublished() || artwork.getOwner().getId().equals(currentAccountId))
                .map(this::toDTO)
                .collect(Collectors.toList());
    }

    private ArtworkDTO toDTO(Artwork artwork) {
        return ArtworkDTO.builder()
                .id(artwork.getId())
                .title(artwork.getTitle())
                .description(artwork.getDescription())
                .isPublished(artwork.isPublished())
                .ownerUsername(artwork.getOwner().getUsername())
                .build();
    }
}
