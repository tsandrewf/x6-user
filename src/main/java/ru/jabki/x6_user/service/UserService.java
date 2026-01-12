package ru.jabki.x6_user.service;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import ru.jabki.x6_user.exception.BadRequestException;
import ru.jabki.x6_user.exception.UserException;
import ru.jabki.x6_user.model.User;
import ru.jabki.x6_user.repository.UserRepository;

@Service
@AllArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    @Transactional(rollbackFor = Exception.class)
    public User create(final User user) {
        validate(user);
        return userRepository.insert(user);
    }

    @Transactional(readOnly = true)
    public User getById(final long id) {
        return userRepository.getById(id);
    }

    @Transactional(readOnly = true)
    public boolean exists(final long id) {
        try {
            userRepository.getById(id);
            return true;
        } catch (BadRequestException e) {
            return false;
        }
    }

    @Transactional(rollbackFor = Exception.class)
    public User update(final User user) {
        validate(user);
        final User existUser = getById(user.getId());
        existUser.setName(user.getName());
        existUser.setEmail(user.getEmail());
        existUser.setLogin(user.getLogin());
        existUser.setBirthday(user.getBirthday());
        userRepository.update(existUser);
        return existUser;
    }

    private void validate(final User user) {
        if (user == null) {
            throw new UserException("Пользователь не задан");
        }
        if (!StringUtils.hasText(user.getName())) {
            throw new UserException("Имя пользователя не задано");
        }
        if (!StringUtils.hasText(user.getEmail())) {
            throw new UserException("Email пользователя не задан");
        }
        if (!user.getEmail().matches("^[\\w-\\.]+@[\\w-]+(\\.[\\w-]+)*\\.[a-z]{2,}$")) {
            throw new UserException("Email пользователя имеет недопустимый формат");
        }
        if (!StringUtils.hasText(user.getLogin())) {
            throw new UserException("Login пользователя не задан");
        }
        if (user.getBirthday() == null) {
            throw new UserException("День рождения пользователя не задан");
        }
        if (user.getBirthday().isAfter(LocalDate.now())) {
            throw new UserException("День рождения пользователя больше текущей даты");
        }
    }
}
