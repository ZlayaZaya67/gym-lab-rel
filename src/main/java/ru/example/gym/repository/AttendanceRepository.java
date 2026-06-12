package ru.example.gym.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ru.example.gym.domain.Attendance;
import java.util.List;

public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    List<Attendance> findByMemberId(Long memberId);
}
