package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.MembershipPlan;


public interface MembershipPlanRepository extends JpaRepository<MembershipPlan, Long> {

}
