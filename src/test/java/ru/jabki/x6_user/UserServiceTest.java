package ru.jabki.x6_user;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;
import ru.jabki.x6_user.exception.UserException;
import ru.jabki.x6_user.model.User;
import ru.jabki.x6_user.repository.UserRepository;
import ru.jabki.x6_user.service.UserService;

import static java.time.LocalDate.now;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private UserService userService;

    @Test
    void createUser_valid() {
        final User user = getUser();

        Mockito.when(userRepository.insert(user)).thenReturn(user);

        User result = userService.create(user);

        assertThat(result).isEqualTo(user);
        verify(userRepository).insert(user);
    }

    @Test
    void createUser_nullName_throwsUserException() {
        final User user = getUser();
        user.setName(null);

        final UserException exception = assertThrows(
                UserException.class,
                () -> userService.create(user)
        );

        assertEquals(exception.getMessage(), "Имя пользователя не задано");

        verify(userRepository, never()).insert(any());
    }

    @Test
    void createUser_nullEmail_throwsUserException() {
        final User user = getUser();
        user.setEmail(null);

        final UserException exception = assertThrows(
                UserException.class,
                () -> userService.create(user)
        );

        assertEquals(exception.getMessage(), "Email пользователя не задан");

        verify(userRepository, never()).insert(any());
    }

    @Test
    void createUser_nullLogin_throwsUserException() {
        final User user = getUser();
        user.setLogin(null);

        final UserException exception = assertThrows(
                UserException.class,
                () -> userService.create(user)
        );

        assertEquals(exception.getMessage(), "Login пользователя не задан");

        verify(userRepository, never()).insert(any());
    }

    @Test
    void createUser_nullBirthday_throwsUserException() {
        final User user = getUser();
        user.setBirthday(null);

        final UserException exception = assertThrows(
                UserException.class,
                () -> userService.create(user)
        );

        assertEquals(exception.getMessage(), "День рождения пользователя не задан");

        verify(userRepository, never()).insert(any());
    }

    @Test
    void createUser_badBirthday_throwsUserException() {
        final User user = getUser();
        user.setBirthday(now().plusDays(1));

        final UserException exception = assertThrows(
                UserException.class,
                () -> userService.create(user)
        );

        assertEquals(exception.getMessage(), "День рождения пользователя больше текущей даты");

        verify(userRepository, never()).insert(any());
    }

    private User getUser() {
        return User.builder()
                .id(1L)
                .name("Test Name")
                .email("email@test.com")
                .login("test_login")
                .birthday(LocalDate.parse("2001-01-20"))
                .build();
    }
}
