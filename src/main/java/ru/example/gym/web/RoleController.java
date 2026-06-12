package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Role;
import ru.example.gym.repository.RoleRepository;

@RestController
@RequestMapping("/api/roles")
public class RoleController extends AbstractCrudController<Role> {
    public RoleController(RoleRepository repository) {
        super(repository, "Роль");
    }

    @Override
    protected void setId(Role entity, Long id) {
        entity.setId(id);
    }
}
