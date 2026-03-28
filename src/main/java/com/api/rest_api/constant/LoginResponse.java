package com.api.rest_api.constant;

import lombok.*;

@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class LoginResponse {
    public static final String SUCCESS = "SUCCESS";
    public static final String FAIL = "FAIL";
    private String status;
    private String message;
}
