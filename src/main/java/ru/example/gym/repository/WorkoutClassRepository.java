package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.WorkoutClass;
import java.util.List;

public interface WorkoutClassRepository extends JpaRepository<WorkoutClass, Long> {
    List<WorkoutClass> findByTrainerId(Long trainerId);
}
