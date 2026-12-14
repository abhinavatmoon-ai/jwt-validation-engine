package com.security.auth.jwtvalidation.api;

import java.time.Instant;
import java.util.concurrent.ThreadLocalRandom;

public record TokenValidationResponse(
        boolean valid,
        String subject,
        Instant expiresAt,
        String errorCode,
        String message

) {
    public static TokenValidationResponse valid(String subject, Instant expiresAt){
        return new TokenValidationResponse(true, subject, expiresAt, null,null);
    }

    public static TokenValidationResponse invalid(String errorCode, String message){
        return new TokenValidationResponse(false, null,null,errorCode,message);
    }

}
