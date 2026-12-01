package com.example.ecommerce.auth;

import jakarta.validation.constraints.*;

public record RegisterRequest(@Email @NotBlank @Size(max=190) String email,@NotBlank @Size(min=10,max=72) String password,@NotBlank @Size(max=120) String fullName) {}
