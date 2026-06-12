package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.WorkoutClass;
import ru.example.gym.repository.WorkoutClassRepository;

@RestController
@RequestMapping("/api/classes")
public class WorkoutClassController extends AbstractCrudController<WorkoutClass> {
    public WorkoutClassController(WorkoutClassRepository repository) {
        super(repository, "Занятие");
    }

    @Override
    protected void setId(WorkoutClass entity, Long id) {
        entity.setId(id);
    }
}
