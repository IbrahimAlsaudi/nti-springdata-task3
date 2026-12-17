package com.ialsaudi.spring_jdbc;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public class UserDao {
    private final JdbcTemplate jdbcTemplate;

    public UserDao(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public int save(User user) {
        String sql = "INSERT INTO users(id, name, email) VALUES (?, ?, ?)";
        return jdbcTemplate.update(
                sql, user.getId(), user.getName(), user.getEmail()
        );
    }

    public List<User> findAll() {
        String sql = "SELECT * FROM users";
        return jdbcTemplate.query(sql, new UserRowMapper());
    } 


    public User findById(Long id) {
        String sql = "SELECT * FROM users WHERE id = ?";
        return jdbcTemplate.queryForObject(
                sql, new UserRowMapper(), id
        );
    }

    public int countUsers() {
        String sql = "SELECT COUNT(*) FROM users";
        return jdbcTemplate.queryForObject(sql, Integer.class);
    }

    public int deleteById(Long id) {
        return jdbcTemplate.update(
                "DELETE FROM users WHERE id = ?", id
        );
    }



}
