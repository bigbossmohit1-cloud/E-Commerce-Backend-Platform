package com.example.ecommerce.auth;

public record AuthResponse(String token,String tokenType,long expiresInSeconds,String email,String role) {}
