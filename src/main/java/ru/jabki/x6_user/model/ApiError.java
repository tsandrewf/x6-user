package ru.jabki.x6_user.model;

import lombok.Data;

@Data
public class ApiError {

    final boolean success;
    final String message;
}
