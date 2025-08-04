package com.tbe.mongo_user_service.api.controller.model;

import jakarta.validation.constraints.NotBlank;

public record UserInput(@NotBlank String name, @NotBlank String email) {
}
