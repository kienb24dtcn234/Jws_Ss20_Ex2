package re.jws_ss20_ex02.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import re.jws_ss20_ex02.entity.Role;
import java.util.Optional;

public interface RoleRepository extends JpaRepository<Role, Long> {
    Optional<Role> findByRoleName(String roleName);
}
