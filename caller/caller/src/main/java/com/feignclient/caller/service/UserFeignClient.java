package com.feignclient.caller.service;

import com.feignclient.caller.dto.UserDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "user", url = "${user.service.url}")
public interface UserFeignClient {

    @GetMapping("/user/list")
    List<UserDTO> userList();

    @GetMapping("/user/{id}")
    UserDTO userGetById(@PathVariable Long id);

}
