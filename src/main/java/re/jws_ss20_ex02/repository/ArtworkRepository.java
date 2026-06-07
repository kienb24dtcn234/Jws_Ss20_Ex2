package re.jws_ss20_ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex02.entity.Artwork;

public interface ArtworkRepository extends JpaRepository<Artwork, Long> {
}
