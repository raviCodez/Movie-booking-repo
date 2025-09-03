package com.booking.demo.dto;

import lombok.Builder;
import lombok.Data;

import java.util.List;
import java.util.Set;

@Data
@Builder
public class LoginResponseDto  {
    private String JwtToken;
    private String username;
    private Set<String> roles;
}
