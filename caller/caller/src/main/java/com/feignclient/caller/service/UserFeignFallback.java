//package com.feignclient.caller.service;
//
//import com.feignclient.caller.dto.UserDTO;
//import com.feignclient.caller.exception.CustomException;
//import org.springframework.stereotype.Component;
//
//import java.util.List;
//
//@Component
//public class UserFeignFallback implements UserFeignClient {
//    @Override
//    public List<UserDTO> userList() {
//        throw new CustomException("Service is unavailable");
//    }
//
//    @Override
//    public UserDTO userGetById(Long id) {
//        throw new CustomException("Service is unavailable");
//    }
//}
