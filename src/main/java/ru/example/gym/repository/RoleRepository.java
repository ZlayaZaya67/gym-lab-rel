package ru.example.gym.repository;

        import org.springframework.data.jpa.repository.JpaRepository;
        import ru.example.gym.domain.Role;
        import java.util.Optional;
import ru.example.gym.domain.RoleName;

        public interface RoleRepository extends JpaRepository<Role, Long> {
            Optional<Role> findByName(RoleName name);
        }
