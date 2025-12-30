package com.entitlements.articles.DTO;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class SignupRequest {

    private String username;
    private String password;
    private String role;      // USER / SUPER_USER
    private String country;
}
