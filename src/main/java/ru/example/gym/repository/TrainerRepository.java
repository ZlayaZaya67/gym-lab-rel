package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.Trainer;


public interface TrainerRepository extends JpaRepository<Trainer, Long> {

}
