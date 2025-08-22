package com.feignclient.caller.service;

import com.feignclient.caller.dto.BookingDTO;
import com.feignclient.caller.dto.UserDTO;
import com.feignclient.caller.exception.CustomException;
import com.feignclient.caller.model.Booking;
import com.feignclient.caller.repository.BookingRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BookingService {
    private final BookingRepository bookingRepository;
    private final UserFeignClient userFeignClient;

    public BookingService(BookingRepository bookingRepository, UserFeignClient userFeignClient) {
        this.bookingRepository = bookingRepository;
        this.userFeignClient = userFeignClient;
    }

    public String createBooking(BookingDTO bookingDTO) {
        try {
            UserDTO user = userFeignClient.userGetById(bookingDTO.getUserId());

            Booking booking = new Booking();
            booking.setBookingName(bookingDTO.getBookingName());
            booking.setBookingCode(bookingDTO.getBookingCode());

            booking.setUserId(user.getId());
            bookingRepository.save(booking);
            return "Booking created successfully for user: " + user.getName();

        } catch (FeignException.NotFound e) {
            return "User not found in provider service";
        } catch (Exception e) {
            return "Unexpected error while creating booking: " + e.getMessage();
        }
    }

    @CircuitBreaker(name = "user", fallbackMethod = "getDefaultUser")
    public Optional<UserDTO> userGetById(Long id) {
        return Optional.of(userFeignClient.userGetById(id));
    }

    public Optional<UserDTO> getDefaultUser(Long id, Throwable ex) {
        throw new CustomException("Service is unavailable");
    }


    public List<UserDTO> userList() {
        return userFeignClient.userList();
    }

}
