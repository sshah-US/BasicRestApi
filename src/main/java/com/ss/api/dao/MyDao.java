package com.ss.api.dao;

import com.ss.api.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class MyDao {

    // Simulate database
    private final List<User> users = new ArrayList<>();

    public MyDao() {
        // Sample data
        users.add(new User(1, "Sapan", "Shah", "Vinodbhai"));
        users.add(new User(2, "Narendra", "Modi", "Damodar"));
    }

    public List<User> findAll() {
        return users;
    }

    public Optional<User> findById(int id) {
        return users.stream().filter(u -> u.getId() == id).findFirst();
    }

    public User save(User user) {
        users.add(user);
        return user;
    }

    public boolean deleteById(int id) {
        return users.removeIf(u -> u.getId() == id);
    }
}

