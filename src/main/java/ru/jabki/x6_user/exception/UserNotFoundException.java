package ru.jabki.x6_user.exception;

public class UserNotFoundException extends UserException {

    public UserNotFoundException() {
        super("Пользователь не найден");
    }
}
