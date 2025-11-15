package com.nadeesha.nadeeshafinal.service;

import com.nadeesha.nadeeshafinal.entity.User;
import com.nadeesha.nadeeshafinal.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    public List<User> getDeliveryStaff() {
        return userRepository.findActiveDeliveryStaff();
    }

    public Optional<User> getUserById(Integer id) {
        return userRepository.findById(id);
    }
}