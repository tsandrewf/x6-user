package ru.jabki.x6_user.repository;

import lombok.AllArgsConstructor;
import org.springframework.dao.DataAccessException;
import org.springframework.jdbc.core.namedparam.MapSqlParameterSource;
import org.springframework.jdbc.core.namedparam.NamedParameterJdbcTemplate;
import org.springframework.stereotype.Repository;
import ru.jabki.x6_user.exception.BadRequestException;
import ru.jabki.x6_user.model.User;

@Repository
@AllArgsConstructor
public class UserRepository {

    private static final String INSERT = """
            INSERT INTO x6_user.user (name, email, login, birthday, create_date)
            VALUES (:name, :email, :login, :birthday, now())
            RETURNING *;
            """;

    private static final String UPDATE = """
            UPDATE x6_user.user
            SET name = :name, email = :email, login = :login, birthday = :birthday, update_date = now()
            WHERE id = :id
            RETURNING *;
            """;

    private static final String GET_BY_ID = """
            SELECT *
            FROM x6_user.user
            WHERE id = :id
            """;

    private final UserMapper userMapper;
    private final NamedParameterJdbcTemplate jdbcTemplate;

    public User insert(final User user) {
        try {
            return jdbcTemplate.queryForObject(INSERT, userToSql(user), userMapper);
        } catch (DataAccessException e) {
            if (e.getMessage().contains("\"user_email_key\"")) {
                throw new BadRequestException(String.format("Пользователь с email '%s' уже существует", user.getEmail()));
            }
            if (e.getMessage().contains("\"user_login_key\"")) {
                throw new BadRequestException(String.format("Пользователь с login '%s' уже существует", user.getLogin()));
            }

            throw e;
        }
    }

    public User update(final User user) {
        return jdbcTemplate.queryForObject(UPDATE, userToSql(user), userMapper);
    }

    public User getById(final Long id) {
        try {
            return jdbcTemplate.queryForObject(GET_BY_ID, new MapSqlParameterSource("id", id), userMapper);
        } catch (DataAccessException e) {
            throw new BadRequestException(String.format("Пользователь с id %s не найден", id));
        }
    }

    public MapSqlParameterSource userToSql(final User user) {
        final MapSqlParameterSource params = new MapSqlParameterSource();

        params.addValue("id", user.getId());
        params.addValue("name", user.getName());
        params.addValue("email", user.getEmail());
        params.addValue("login", user.getLogin());
        params.addValue("birthday", user.getBirthday());

        return params;
    }
}
