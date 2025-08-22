package com.feignclient.provider.util;

import com.feignclient.provider.response.ApiResponse;

public class CommonUtil {
    private CommonUtil() {
    }

    public static ApiResponse getApiResponse(int status, String message) {
        return new ApiResponse(status, message, null);
    }
}
