package com.example.grocery_auth.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record RegisterRequest(@NotBlank String name,
                              @NotBlank @Size(min = 8) String password,
                              @NotBlank @Email String email) {
}
