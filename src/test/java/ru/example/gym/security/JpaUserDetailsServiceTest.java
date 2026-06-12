package ru.example.gym.security;

import org.junit.jupiter.api.Test;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import ru.example.gym.domain.AppUser;
import ru.example.gym.domain.Role;
import ru.example.gym.domain.RoleName;
import ru.example.gym.repository.AppUserRepository;

import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class JpaUserDetailsServiceTest {
    @Test
    void shouldLoadUserWithAuthorities() {
        AppUserRepository repository = mock(AppUserRepository.class);
        Role role = new Role();
        role.setName(RoleName.ADMIN);
        AppUser user = new AppUser();
        user.setUsername("admin");
        user.setPassword("{noop}admin123");
        user.getRoles().add(role);

        when(repository.findByUsername("admin")).thenReturn(Optional.of(user));
        JpaUserDetailsService service = new JpaUserDetailsService(repository);

        var details = service.loadUserByUsername("admin");

        assertThat(details.getUsername()).isEqualTo("admin");
        assertThat(details.getAuthorities()).extracting("authority").contains("ROLE_ADMIN");
    }

    @Test
    void shouldThrowWhenUserNotFound() {
        AppUserRepository repository = mock(AppUserRepository.class);
        when(repository.findByUsername("missing")).thenReturn(Optional.empty());
        JpaUserDetailsService service = new JpaUserDetailsService(repository);

        assertThatThrownBy(() -> service.loadUserByUsername("missing"))
                .isInstanceOf(UsernameNotFoundException.class);
    }
}
