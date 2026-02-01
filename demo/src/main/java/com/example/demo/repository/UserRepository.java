package com.example.demo.repository;

import java.util.List;

import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.example.demo.exception.UserNotFoundException;
import com.example.demo.model.GreetingRequest;

@Repository
public class UserRepository {

    private final JdbcTemplate jdbc;

    // Spring injects JdbcTemplate automatically
    public UserRepository(JdbcTemplate jdbc) {
        this.jdbc = jdbc;
    }

    public void saveUser(String username, String email) {
        String sql = "INSERT INTO users (username, email) VALUES (?, ?)";
        // .update is used for INSERT, UPDATE, and DELETE
        jdbc.update(sql, username, email);
    }

    public List<GreetingRequest> getallUser() {
        String sql = "SELECT * FROM users";
    
        // RowMapper tells JDBC how to turn a database row into a Java UserRequest
        return jdbc.query(sql, (rs, rowNum) -> new GreetingRequest(
            rs.getString("username"),
            rs.getString("email")
        ));
    }

    public GreetingRequest getUserbyName(String name) {
        String sql = "SELECT * FROM users WHERE username = ?";
        try {
            return jdbc.queryForObject(sql, (rs, rowNum) -> new GreetingRequest(
                    rs.getString("username"),
                    rs.getString("email")),
                    name);
        } catch (EmptyResultDataAccessException e) {
            // Just throw it! The Global Handler will catch it.
            throw new UserNotFoundException("User with name '" + name + "' does not exist.");
        }
    }
    
    public GreetingRequest updateEmail(String name,String email){
        String sql = "UPDATE users SET email = ? where username = ?";
        try{
            int rowsAffected = jdbc.update(sql,email,name);
            if(rowsAffected==0){
                throw new UserNotFoundException(
                    "User with name '" + name + "' does not exist"
                );
            }
            String sql2 = "SELECT * FROM users WHERE username = ?";
            return jdbc.queryForObject(sql2, (rs, rowNum) -> new GreetingRequest(
                    rs.getString("username"),
                    rs.getString("email")),
                    name);
        } catch (EmptyResultDataAccessException e) {
            // Just throw it! The Global Handler will catch it.
            throw new UserNotFoundException("User with name '" + name + "' does not exist.");
        }
    }

}