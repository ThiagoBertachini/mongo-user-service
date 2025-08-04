package com.tbe.mongo_user_service.api.client;

import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@RequiredArgsConstructor
@Service
public class UserDetailService {

    private final UserDetailClient userDetailClient;

    @CircuitBreaker(name = "userDetailClient", fallbackMethod = "fallBack")
    public void userDetail(String id) {
        userDetailClient.userDetail(id);
    }

    private void fallBack(String id) {
        // TODO
    }

}
