package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Membership;
import ru.example.gym.repository.MembershipRepository;

@RestController
@RequestMapping("/api/memberships")
public class MembershipController extends AbstractCrudController<Membership> {
    public MembershipController(MembershipRepository repository) {
        super(repository, "Абонемент");
    }

    @Override
    protected void setId(Membership entity, Long id) {
        entity.setId(id);
    }
}
