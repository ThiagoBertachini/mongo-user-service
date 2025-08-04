package com.tbe.mongo_user_service.domain.models;

import com.tbe.mongo_user_service.api.controller.model.UserOutput;
import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Builder
@Data
@Document("users")
public class User {
    @Id
    private String id;
    private String name;
    private String email;
    private LocalDate createdAt;

    public UserOutput toOutput() {
        return new UserOutput(name, email, createdAt);
    }
}
