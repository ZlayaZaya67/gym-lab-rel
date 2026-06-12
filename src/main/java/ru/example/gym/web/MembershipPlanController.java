package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.MembershipPlan;
import ru.example.gym.repository.MembershipPlanRepository;

@RestController
@RequestMapping("/api/membership-plans")
public class MembershipPlanController extends AbstractCrudController<MembershipPlan> {
    public MembershipPlanController(MembershipPlanRepository repository) {
        super(repository, "Тариф");
    }

    @Override
    protected void setId(MembershipPlan entity, Long id) {
        entity.setId(id);
    }
}
