package re.jws_ss20_ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex02.entity.Account;
import java.util.Optional;

public interface AccountRepository extends JpaRepository<Account, Long> {
    Optional<Account> findByUsername(String username);
}
