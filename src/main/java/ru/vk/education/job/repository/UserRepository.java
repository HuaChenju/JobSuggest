package ru.vk.education.job.repository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;
import ru.vk.education.job.domain.User;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

// public User createUserInRepo(String username, HashSet<String> skills, double experience)
//public List<User> getAllUsers()
 // public User getUserByName(String username)

@Repository
public class UserRepository {
    private final JdbcTemplate jdbcTemplate;

    @Autowired
    public UserRepository(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public User saveUser(String username, HashSet<String> skills, double experience) {
        User user = new User(username, skills, experience);
        save(user);
        return user;
    }

    public void save(User user) {
        String sql = "INSERT INTO users (name, skills, exp) VALUES (?, ?, ?) ON CONFLICT (name) DO NOTHING";
        jdbcTemplate.update(sql, user.getName(), String.join(",", user.getSkills()), user.getExp());
    }

    public User getUserByName(String name) {
        String sql = "SELECT * FROM users WHERE name = ?";
        User user = jdbcTemplate.queryForObject(sql, new UserMapper(), name);
        return user;
    }

    private static class UserMapper implements RowMapper<User> {
        @Override
        public User mapRow(ResultSet rs, int rowNum) throws SQLException {
            String name = rs.getString("name");
            String skills = rs.getString("skills");
            double exp = rs.getDouble("exp");
            HashSet<String> skillSet = new HashSet<>(Arrays.asList(skills.split(",")));

            User user = new User(name, skillSet, exp);
            return user;
        }
    }

    public List<User> getAllUsers() {
        String sql = "SELECT * FROM users";
        List<User> users = jdbcTemplate.query(sql, new UserMapper());
        return users;
    }
}
