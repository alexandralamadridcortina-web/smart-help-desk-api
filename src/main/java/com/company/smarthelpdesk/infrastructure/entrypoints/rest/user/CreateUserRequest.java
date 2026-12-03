package com.company.smarthelpdesk.infrastructure.entrypoints.rest.user;

import jakarta.validation.constraints.Email;

import jakarta.validation.constraints.NotBlank;

import jakarta.validation.constraints.Size;

public record CreateUserRequest(

        @NotBlank(message = "Full name is required")

        @Size(min = 3, max = 100,

                message = "Full name must contain between 3 and 100 characters")

        String fullName,

        @NotBlank(message = "Email is required")

        @Email(message = "Email format is invalid")

        String email

) {

}
