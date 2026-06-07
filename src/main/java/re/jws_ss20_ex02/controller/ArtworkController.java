package re.jws_ss20_ex02.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import re.jws_ss20_ex02.dto. ArtworkDTO;
import re.jws_ss20_ex02.service.ArtworkService;
import java.util.List;

@RestController
@RequestMapping("/api/gallery/artworks")
@RequiredArgsConstructor
public class ArtworkController {

    private final ArtworkService artworkService;

    @GetMapping
    public ResponseEntity<List<ArtworkDTO>> getArtworks() {
        return ResponseEntity.ok(artworkService.getArtworks());
    }
}
