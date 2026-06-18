package com.jk.orderservice.controller;

import com.jk.orderservice.client.CreateUserRequest;
import com.jk.orderservice.dto.UpdateUserRequest;
import com.jk.orderservice.model.User;
import com.jk.orderservice.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.HandlerMapping;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired
    private OrderService orderService;
//    @Autowired
//    private HandlerMapping resourceHandlerMapping;

    @GetMapping("/users/create")
    public ResponseEntity<User> createUser(@Valid @RequestBody CreateUserRequest request){
        User user = orderService.createUser(request);
        return new ResponseEntity<>(user, HttpStatus.CREATED);
    }

    @GetMapping("/users/{userId}")
    public ResponseEntity<User> getUserById(@PathVariable Integer userId){
        User user = orderService.getUserById(userId);
        return ResponseEntity.ok(user);
    }

    @GetMapping("/users")
    public ResponseEntity<List<User>> getAllUsers(
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "Size", defaultValue = "10") int size){
        List<User> users = orderService.getAllUsers();
        return ResponseEntity.ok(users);
    }

    @PutMapping("/users/{userId}")
    public ResponseEntity<User> updateUser(@PathVariable("userId") int userId,
                                           @Valid @RequestBody UpdateUserRequest request){
        User user = orderService.updateUser(userId,request);
        return ResponseEntity.ok(user);
    }

    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> deleteUser(@PathVariable("userId") int userId){
        orderService.deleteUser(userId);
        return ResponseEntity.noContent().build();
    }
}
