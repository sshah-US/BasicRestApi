package com.ss.api.service;

import com.ss.api.dao.MyDao;
import com.ss.api.entity.User;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class MyService {

    private final MyDao myDao;

    // Constructor Injection
    public MyService(MyDao myDao) {
        this.myDao = myDao;
    }

    public List<User> getAllUsers() {
        return myDao.findAll();
    }

    public Optional<User> getUserById(int id) {
        return myDao.findById(id);
    }

    public User addUser(User user) {
        return myDao.save(user);
    }

    public boolean deleteUser(int id) {
        return myDao.deleteById(id);
    }
}

