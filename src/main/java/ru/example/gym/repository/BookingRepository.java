package ru.example.gym.repository;

    import org.springframework.data.jpa.repository.JpaRepository;
    import ru.example.gym.domain.Booking;
    import java.util.List;

    public interface BookingRepository extends JpaRepository<Booking, Long> {
        List<Booking> findByMemberId(Long memberId);
List<Booking> findByWorkoutClassId(Long workoutClassId);
    }
