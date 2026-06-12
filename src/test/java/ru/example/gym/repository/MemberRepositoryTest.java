package ru.example.gym.repository;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import ru.example.gym.domain.Member;

import java.time.LocalDate;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
@ActiveProfiles("test")
class MemberRepositoryTest {
    @Autowired
    private MemberRepository memberRepository;

    @Test
    void shouldSaveMember() {
        Member member = new Member();
        member.setFullName("Репозиторий Тест");
        member.setPhone("+79990000000");
        member.setEmail("repo@example.com");
        member.setBirthDate(LocalDate.of(1999, 2, 2));

        Member saved = memberRepository.save(member);

        assertThat(saved.getId()).isNotNull();
        assertThat(memberRepository.existsByEmail("repo@example.com")).isTrue();
    }
}
