package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.AppUser;
import ru.example.gym.repository.AppUserRepository;

@RestController
@RequestMapping("/api/users")
public class AppUserController extends AbstractCrudController<AppUser> {
    public AppUserController(AppUserRepository repository) {
        super(repository, "Пользователь");
    }

    @Override
    protected void setId(AppUser entity, Long id) {
        entity.setId(id);
    }
}
