package com.feignclient.provider.controller;

import com.feignclient.provider.dto.UserDTO;
import com.feignclient.provider.response.ApiResponse;
import com.feignclient.provider.service.UserService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/user")
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping
    private ApiResponse createUser(@RequestBody UserDTO userDTO){
        return userService.createUser(userDTO);
    }

    @GetMapping("{id}")
    private UserDTO userGetById(@PathVariable Long id){
        return userService.userGetById(id);
    }

    @GetMapping("/list")
    private List<UserDTO> userList(){
        return userService.userList();
    }

}
