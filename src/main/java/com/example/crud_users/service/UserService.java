package com.example.crud_users.service;

import com.example.crud_users.dto.UserRequestDTO;
import com.example.crud_users.dto.UserResponseDTO;
import com.example.crud_users.repository.UserRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import com.example.crud_users.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service

public class UserService {
    @Autowired
    private  UserRepository userRepository;

    public UserResponseDTO createUser(UserRequestDTO request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new IllegalArgumentException("Email already exists");
        }

        User user = new User();
        user.setEmail(request.getEmail());
        user.setName(request.getName());

        User savedUser = userRepository.save(user);

        return new UserResponseDTO(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }

    public List<User> getAllUsers() {
         return userRepository.findAll();
    }

    public User getUserById(Long id) {
        return userRepository.findById(id).orElseThrow(()->new RuntimeException("User not found with id : " +id));
    }


    public void deleteUser(Long id) {
        if (!userRepository.existsById(id)) {
            throw new RuntimeException("User not found with id: " + id);
        }
        userRepository.deleteById(id);
    }
}


