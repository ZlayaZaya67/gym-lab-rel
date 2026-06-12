package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Trainer;
import ru.example.gym.repository.TrainerRepository;

@RestController
@RequestMapping("/api/trainers")
public class TrainerController extends AbstractCrudController<Trainer> {
    public TrainerController(TrainerRepository repository) {
        super(repository, "Тренер");
    }

    @Override
    protected void setId(Trainer entity, Long id) {
        entity.setId(id);
    }
}
