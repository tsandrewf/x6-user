package ru.jabki.x6_user.model;

import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
public class User {

    private Long id;
    private String name;
    private String email;
    private String login;
    private LocalDate birthday;
    private LocalDateTime createDate;
    private LocalDateTime updateDate;
}
