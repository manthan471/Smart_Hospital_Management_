package com.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.dao.UserRepository;
import com.model.User;

import java.util.List;

@Service
public class UserService {

	@Autowired
     UserRepository repo;

    public UserService(UserRepository repo) {
        this.repo = repo;
    }

    // ✅ Register User
    public User LoginUser(User user) {
    	 
        return repo.save(user);
    }

    // 📋 Get All Users
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ❌ Delete User
    public String deleteUser(Long id) {
        repo.deleteById(id);
        return "User deleted";
    }

    // 🔄 Update User
    public User updateUser(Long id, User newUser) {

        User user = repo.findById(id).orElseThrow();

        user.setName(newUser.getName());
        user.setEmail(newUser.getEmail());
        user.setPassword(newUser.getPassword());

        return repo.save(user);
    }
}