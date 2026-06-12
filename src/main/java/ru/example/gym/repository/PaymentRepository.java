package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.Payment;
import java.util.List;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
    List<Payment> findByMemberId(Long memberId);
}
