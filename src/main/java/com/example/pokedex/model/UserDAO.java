package com.example.pokedex.model;

import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import jakarta.annotation.PostConstruct;

@Repository
public class UserDAO {
    @Autowired
	DataSource dataSource;
 
	JdbcTemplate jdbc;
 
	@PostConstruct
	private void initialize() {
		jdbc = new JdbcTemplate(dataSource);
	}

    public void inserirUsuario(User user){
        String sql = "INSERT INTO users(username, email, password) VALUES(?,?,?)";
        Object[] obj = new Object[3];
        obj[0] = user.getUsername();
        obj[1] = user.getEmail();
        obj[2] = user.getPassword();
        jdbc.update(sql,obj);
    }

    public User buscarPorEmail(String email) {
        String sql = "SELECT * FROM users WHERE email = ?";
        Object[] obj = new Object[1];
        obj[0] = email;
        return jdbc.queryForObject(sql, obj, (rs, rowNum) -> {
            User user = new User();
            user.setId(rs.getInt("id"));
            user.setUsername(rs.getString("username"));
            user.setEmail(rs.getString("email"));
            user.setPassword(rs.getString("password"));
            return user;
        });
    }

    public void atualizarUsuario(User user) {
        String sql = "UPDATE users SET username = ? WHERE id = ?";
        Object[] obj = new Object[2];
        obj[0] = user.getUsername();
        obj[1] = user.getId();
        jdbc.update(sql, obj);
    }

    public void atualizarEmail(User user) {
        String sql = "UPDATE users SET email = ? WHERE id = ?";
        Object[] obj = new Object[2];
        obj[0] = user.getEmail();
        obj[1] = user.getId();
        jdbc.update(sql, obj);
    }
}
    