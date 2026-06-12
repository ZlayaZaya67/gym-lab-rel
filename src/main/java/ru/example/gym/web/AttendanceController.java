package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Attendance;
import ru.example.gym.repository.AttendanceRepository;

@RestController
@RequestMapping("/api/attendances")
public class AttendanceController extends AbstractCrudController<Attendance> {
    public AttendanceController(AttendanceRepository repository) {
        super(repository, "Посещение");
    }

    @Override
    protected void setId(Attendance entity, Long id) {
        entity.setId(id);
    }
}
