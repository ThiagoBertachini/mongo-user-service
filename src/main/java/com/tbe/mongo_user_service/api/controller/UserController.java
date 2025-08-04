package com.tbe.mongo_user_service.api.controller;

import com.tbe.mongo_user_service.api.controller.model.UserInput;
import com.tbe.mongo_user_service.api.controller.model.UserOutput;
import com.tbe.mongo_user_service.domain.models.User;
import com.tbe.mongo_user_service.domain.services.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.stream.Collectors;

@RequiredArgsConstructor
@RestController
@RequestMapping("api/v1/users")
public class UserController {

    private final UserService userService;

    @PostMapping
    public UserOutput createUser(@Valid @RequestBody UserInput userInput) {
        return userService.createUser(userInput);
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> get(@PathVariable String id) {
        return userService.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping
    public ResponseEntity<Page<User>> list(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size
    ) {
        Pageable p = PageRequest.of(page, size);
        Page<User> result = userService.list(p).stream().collect(
                Collectors.collectingAndThen(Collectors.toList(),
                        list -> new PageImpl<>(list, p, list.size()))
        );
        return ResponseEntity.ok(result);
    }

    @PutMapping("/{id}")
    public ResponseEntity<User> update(@PathVariable String id,
                                       @Valid @RequestBody UserInput input) {
        return ResponseEntity.ok(userService.updateUser(id, input));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable String id) {
        userService.deleteUser(id);
        return ResponseEntity.noContent().build();
    }
}
