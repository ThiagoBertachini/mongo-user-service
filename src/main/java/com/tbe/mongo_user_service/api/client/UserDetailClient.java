package com.tbe.mongo_user_service.api.client;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PostExchange;

@HttpExchange("/api/users")
public interface UserDetailClient {
    @PostExchange
    void userDetail(@RequestBody Object user);

}
