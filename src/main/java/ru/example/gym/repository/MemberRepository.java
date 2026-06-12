package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.Member;


public interface MemberRepository extends JpaRepository<Member, Long> {
    boolean existsByEmail(String email);
}
