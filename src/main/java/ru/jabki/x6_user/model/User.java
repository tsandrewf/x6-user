package ru.jabki.x6_user.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
@Builder
public class User {

    private Long id;
    private String name;
    private String email;
    private String login;
    private LocalDate birthday;
}
