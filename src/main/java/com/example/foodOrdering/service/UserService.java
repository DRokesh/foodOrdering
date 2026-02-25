package com.example.foodOrdering.service;


import com.example.foodOrdering.entity.Users;
import com.example.foodOrdering.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    private final UserRepository repository;

    @Autowired
    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    @Cacheable("users")
    public Users getUser(Long id) {
        return repository.findById(id).orElseThrow();
    }

    public Users createUser(Users user) {
        return repository.save(user);
    }
}