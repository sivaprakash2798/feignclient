package com.feignclient.caller.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookingDTO {
    private String bookingName;
    private String bookingCode;
    private Long userId;
}
