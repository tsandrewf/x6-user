package ru.jabki.x6_user.repository;

import org.springframework.stereotype.Component;
import ru.jabki.x6_user.model.User;
import org.springframework.jdbc.core.RowMapper;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class UserMapper implements RowMapper<User> {

    @Override
    public User mapRow(ResultSet rs, int rowNum) throws SQLException {
        return User.builder()
                .id(rs.getLong("id"))
                .name(rs.getString("name"))
                .email(rs.getString("email"))
                .login(rs.getString("login"))
                .birthday(rs.getDate("birthday").toLocalDate())
                .createDate(rs.getTimestamp("create_date") == null ? null : rs.getTimestamp("create_date").toLocalDateTime())
                .updateDate(rs.getTimestamp("update_date") == null ? null : rs.getTimestamp("update_date").toLocalDateTime())
                .build();
    }
}
