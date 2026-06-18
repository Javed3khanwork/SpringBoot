package com.jk.orderservice.client;

import com.jk.orderservice.dto.UpdateUserRequest;
import com.jk.orderservice.model.User;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@FeignClient(name = "user-service", url = "${user-service.url}")
public interface UserServiceClient {

    @PostMapping("/api/users/create")
    User createUser(@RequestBody CreateUserRequest request);

    @GetMapping("/api/user/{userId}")
    User getUserById(@PathVariable("userId") Integer userId);

    @GetMapping("/api/users")
    List<User> getAllUsers();

    @GetMapping("/api/users")
    List<User> getAllUsers(@RequestParam(value = "page", defaultValue = "0") int page,
                           @RequestParam(value = "size", defaultValue = "10")int size);

    @PutMapping("/api/users/{userId}")
    User updateUser(@PathVariable("userId") Integer userId,
                    @RequestBody UpdateUserRequest request);

    @DeleteMapping("/api/user/{userId}")
    User deletUser(@PathVariable("userId") Integer userId);


}
