package com.example.todo.service;

import com.example.todo.dao.UserDao;
import com.example.todo.model.User;

import java.util.Optional;

public class UserService {
    private static final UserService INSTANCE = new UserService();
    private static final UserDao userDao = UserDao.getINSTANCE();

    public Optional<User> login(String username, String password) {

        Optional<User> userOptional = userDao.findByUsername(username);

        if (userOptional.isPresent()) {
            User user = userOptional.get();
            if (user.getPassword().equals(password)) {
                return userOptional;
            }
        }
        return Optional.empty();
    }

    public User register(User user) {
        Optional<User> existingUser = userDao.findByUsername(user.getUsername());

        if (existingUser.isPresent()) {
            throw new RuntimeException("Username is already present");
        }
        return userDao.save(user);
    }

    public Optional<User> findById(Long id) {
        return userDao.findById(id);
    }

    public static UserService getInstance() {
        return UserService.INSTANCE;
    }
    private UserService(){}
}
