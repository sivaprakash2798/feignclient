package com.feignclient.provider.service;

import com.feignclient.provider.dto.UserDTO;
import com.feignclient.provider.model.User;
import com.feignclient.provider.repository.UserRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public String createUser(UserDTO userDTO) {
        User user = new User();
        if(userRepository.existsByEmailOrPhone(userDTO.getEmail(), userDTO.getPhone())){
            return "email or phone already exists";
        }
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPhone(userDTO.getPhone());
        user.setIsActive(true);
        userRepository.save(user);
        return "user created";
    }

//    public UserDTO userGetById(Long id) {
//        User user = userRepository.findByIdAndIsActiveTrue(id).orElseThrow(()->new RuntimeException("User not found"));
//        return getUserDTO(user);
//    }
public UserDTO userGetById(Long id) {
    User user = userRepository.findByIdAndIsActiveTrue(id)
            .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User not found"));
    return getUserDTO(user);
}

    public List<UserDTO> userList() {
        return userRepository.findByIsActiveTrue().stream().map(UserService::getUserDTO).toList();
    }

    private static UserDTO getUserDTO(User user) {
        UserDTO dto = new UserDTO();
        dto.setId(user.getId());
        dto.setName(user.getName());
        dto.setEmail(user.getEmail());
        dto.setPhone(user.getPhone());
        return dto;
    }
}
