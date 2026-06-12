package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Equipment;
import ru.example.gym.repository.EquipmentRepository;

@RestController
@RequestMapping("/api/equipment")
public class EquipmentController extends AbstractCrudController<Equipment> {
    public EquipmentController(EquipmentRepository repository) {
        super(repository, "Оборудование");
    }

    @Override
    protected void setId(Equipment entity, Long id) {
        entity.setId(id);
    }
}
