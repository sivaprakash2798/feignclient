package com.feignclient.caller.util;

import com.feignclient.caller.response.ApiResponse;

public class CommonUtil {
    private CommonUtil() {
    }

    public static ApiResponse getApiResponse(int status, String message) {
        return new ApiResponse(status, message, null);
    }
}
