package re.jws_ss20_ex02.service;

import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import re.jws_ss20_ex02.dto.AuthResponse;
import re.jws_ss20_ex02.dto. LoginRequest;
import re.jws_ss20_ex02.dto.RefreshTokenRequest;
import re.jws_ss20_ex02.entity.Account;
import re.jws_ss20_ex02.entity.TokenSession;
import re.jws_ss20_ex02.repository.AccountRepository;
import re.jws_ss20_ex02.repository.TokenSessionRepository;
import java.util.List;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AccountRepository accountRepository;
    private final TokenSessionRepository tokenSessionRepository;
    private final JwtService jwtService;

    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(request.getUsername(), request.getPassword())
        );

        Account account = accountRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Account not found"));

        String accessToken = jwtService.generateAccessToken(account);
        String refreshToken = jwtService.generateRefreshToken(account);

        TokenSession session = TokenSession.builder()
                .refreshTokenValue(refreshToken)
                .revoked(false)
                .expired(false)
                .account(account)
                .build();
        tokenSessionRepository.save(session);

        return new AuthResponse(accessToken, refreshToken);
    }

    public AuthResponse refreshToken(RefreshTokenRequest request) {
        String refreshToken = request.getRefreshToken();
        String username = jwtService.extractUsername(refreshToken);

        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        TokenSession session = tokenSessionRepository.findByRefreshTokenValue(refreshToken)
                .orElseThrow(() -> new RuntimeException("Refresh token not found"));

        if (session.isRevoked() || session.isExpired()) {
            throw new RuntimeException("Refresh token has been revoked");
        }

        if (jwtService.isTokenExpired(refreshToken)) {
            throw new RuntimeException("Refresh token has expired");
        }

        String newAccessToken = jwtService.generateAccessToken(account);
        return new AuthResponse(newAccessToken, refreshToken);
    }

    public void logout(String username) {
        Account account = accountRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("Account not found"));

        List<TokenSession> validSessions = tokenSessionRepository.findAllValidSessionsByAccount(account.getId());

        validSessions.stream().forEach(session -> {
            session.setRevoked(true);
            session.setExpired(true);
        });

        tokenSessionRepository.saveAll(validSessions);
        SecurityContextHolder.clearContext();
    }
}
