package re.jws_ss20_ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import re.jws_ss20_ex02.entity.TokenSession;
import java.util.List;
import java.util.Optional;

public interface TokenSessionRepository extends JpaRepository<TokenSession, Long> {
    Optional<TokenSession> findByRefreshTokenValue(String refreshTokenValue);

    @Query("SELECT t FROM TokenSession t WHERE t.account.id = :accountId AND t.revoked = false AND t.expired = false")
    List<TokenSession> findAllValidSessionsByAccount(@Param("accountId") Long accountId);
}
