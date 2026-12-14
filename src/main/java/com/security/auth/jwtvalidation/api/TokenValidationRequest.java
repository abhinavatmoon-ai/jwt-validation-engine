package com.security.auth.jwtvalidation.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record TokenValidationRequest(
        @NotBlank(message = "tocken must not be blank")
        @Size(max = 16_384, message = "tocken must not exceed 16384 character")
        String token
){

}