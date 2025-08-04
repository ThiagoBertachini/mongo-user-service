package com.tbe.mongo_user_service.api.controller.model;

import java.time.LocalDate;

public record UserOutput(String name, String email, LocalDate createdAt) {
}
