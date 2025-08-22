package com.feignclient.caller.controller;

import com.feignclient.caller.dto.BookingDTO;
import com.feignclient.caller.dto.UserDTO;
import com.feignclient.caller.response.ApiResponse;
import com.feignclient.caller.service.BookingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/booking")
public class BookingController {

    private final BookingService bookingService;

    public BookingController(BookingService bookingService) {
        this.bookingService = bookingService;
    }

    @PostMapping
    private ApiResponse createBooking(@RequestBody BookingDTO bookingDTO){
        return bookingService.createBooking(bookingDTO);
    }

    @GetMapping("/user/list")
    private List<UserDTO> userList(){
        return bookingService.userList();
    }

    @GetMapping("/user/{id}")
    private Optional<UserDTO> userGetById(@PathVariable Long id){
        return bookingService.userGetById(id);
    }

}
