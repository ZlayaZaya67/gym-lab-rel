package ru.example.gym.web;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.example.gym.domain.Member;
import ru.example.gym.repository.MemberRepository;

@RestController
@RequestMapping("/api/members")
public class MemberController extends AbstractCrudController<Member> {
    public MemberController(MemberRepository repository) {
        super(repository, "Клиент");
    }

    @Override
    protected void setId(Member entity, Long id) {
        entity.setId(id);
    }
}
