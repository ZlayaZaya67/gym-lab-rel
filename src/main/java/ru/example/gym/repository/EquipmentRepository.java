package ru.example.gym.repository;

        import org.springframework.data.jpa.repository.JpaRepository;
        import ru.example.gym.domain.Equipment;
        import java.util.List;
import ru.example.gym.domain.EquipmentStatus;

        public interface EquipmentRepository extends JpaRepository<Equipment, Long> {
            List<Equipment> findByStatus(EquipmentStatus status);
        }
