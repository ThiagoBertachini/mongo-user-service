package com.tbe.mongo_user_service.domain.services;

import com.tbe.mongo_user_service.api.client.UserDetailClient;
import com.tbe.mongo_user_service.api.client.UserDetailService;
import com.tbe.mongo_user_service.api.controller.model.UserInput;
import com.tbe.mongo_user_service.api.controller.model.UserOutput;
import com.tbe.mongo_user_service.domain.models.User;
import com.tbe.mongo_user_service.domain.repositories.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.SneakyThrows;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Optional;

@RequiredArgsConstructor
@Service
public class UserService {

    private final UserRepository userRepository;
    private final RabbitTemplate rabbitTemplate;
    private final UserDetailService userDetailService;

    private static final String EXCHANGE = "user.exchange";
    private static final String ROUTING_KEY = "user.created";

    @SneakyThrows
    public UserOutput createUser(UserInput userInput) {
        if (userRepository.existsByEmail(userInput.email())) {
            throw new IllegalAccessException("User with email " + userInput.email() + " already exists");
        }

        var user = User.builder()
                .name(userInput.name())
                .email(userInput.email())
                .createdAt(LocalDate.now())
                .build();

        userDetailService.userDetail(user.getId());

        User savedUser = userRepository.save(user);

        rabbitTemplate.convertAndSend(EXCHANGE, ROUTING_KEY,
                Map.of("userId", savedUser.getId(),
                        "name", savedUser.getName(),
                        "email", savedUser.getEmail()));

        return savedUser.toOutput();
    }

    public Optional<User> findById(String id) {
        return userRepository.findById(id);
    }

    public List<User> list(Pageable pageable) {
        return userRepository.findAll(pageable).getContent();
    }

    public User updateUser(String id, UserInput userInput) {
        var user = findById(id).orElseThrow(
                () -> new NoSuchElementException("User with id " + id + " not found"));

        user.setName(userInput.name());
        user.setEmail(userInput.email());

        return userRepository.save(user);
    }

    public void deleteUser(String id) {
        userRepository.deleteById(id);
    }
}
