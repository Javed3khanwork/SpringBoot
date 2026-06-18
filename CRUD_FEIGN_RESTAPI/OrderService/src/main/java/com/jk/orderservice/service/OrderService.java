package com.jk.orderservice.service;

import com.jk.orderservice.client.CreateUserRequest;
import com.jk.orderservice.client.UserServiceClient;
import com.jk.orderservice.dto.UpdateUserRequest;
import com.jk.orderservice.model.User;
import feign.FeignException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.openfeign.loadbalancer.LoadBalancerFeignRequestTransformer;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class OrderService {

    private static final Logger logger =
            LoggerFactory.getLogger(OrderService.class);

    @Autowired
    private UserServiceClient userServiceClient;

//    @Autowired
//    private LoadBalancerFeignRequestTransformer loadBalancerFeignRequestTransformer;

    // Create User
    public User createUser(CreateUserRequest request) {
        try {
            User createdUser = userServiceClient.createUser(request);
            logger.info("Successfully created User !", createdUser.getName());
            return createdUser;
        } catch (FeignException.BadGateway e) {
            logger.error("Invalid Bad Request", e.getMessage());
            throw new RuntimeException("Invalid Bad Request");
        } catch (FeignException.Conflict e) {
            logger.error("User already Exists", e.getMessage());
            throw new RuntimeException("User Already Exists");
        } catch (FeignException e) {
            logger.error("Error Creating user", e.getMessage());
            throw new RuntimeException("Failed to create user due to service error");
        }
    }

    public User getUserById(Integer userId) {
        try {
            User user = userServiceClient.getUserById(userId);
            logger.info("Retrived User", user.getName());
            return user;
        } catch (FeignException.NotFound e) {
            logger.error("User not Found", userId);
            throw new RuntimeException("User Not Found" + userId);
        } catch (FeignException e) {
            logger.error("Exception in getUser By Id", e.getMessage());
            throw new RuntimeException("Execption in getUser By Id");
        }
    }

    public List<User> getAllUsers() {
        try {
            List<User> userList = userServiceClient.getAllUsers();
            logger.info("Get All Users list");
            return userList;
        } catch (FeignException e) {
            logger.error("Get All User List");
            throw new RuntimeException("Get ALL USER List");
        }
    }

    public List<User> getAllUsers(int page, int size) {
        try {
            List<User> userList = userServiceClient.getAllUsers(page, size);
            logger.info("Get all user from page and Size");
            return userList;
        } catch (FeignException e) {
            logger.error("Exception in getAllUser page and size");
            throw new RuntimeException("Excpetion in get All user page and Size");
        }
    }

    public User updateUser(Integer userId, UpdateUserRequest request) {
        try {
            User updateUser = userServiceClient.updateUser(userId, request);
            logger.info("User updated", updateUser.getName());
            return updateUser;
        } catch (FeignException e) {
            logger.error("Exception in update User", e.getMessage());
            throw new RuntimeException("Excpetion in Update User");
        }
    }

    public void deleteUser(Integer userId) {
        try {
            userServiceClient.deletUser(userId);
            logger.info("Delete User");
        } catch (FeignException e) {
            logger.error("Error at Delete User");
            throw new RuntimeException("Error at Delete user");
        }
    }

    // Business Logic Methods

    public void processOrderWithUserCreation(Integer orderId, CreateUserRequest userRequest) {
        User user = createUser(userRequest);
        logger.info("Processing Order for new user", orderId, user.getId(), user.getName());
        // Order processing logic here
    }

    public void processOrderWithUserValidation(Integer orderId, Integer userId) {
        User user = getUserById(userId);
        validateUser(user);
        logger.info("Processing order for valudation user", orderId, user.getName());
        // Order Processing logic here
    }

    private void validateUser(User user) {
        if (user.getEmail() == null || user.getEmail().isEmpty()) {
            throw new RuntimeException("user EMail is required ");
        }

        if (user.getName() == null || user.getName().trim().isEmpty()) {
            throw new RuntimeException("User Name is required for Order Processing");
        }
    }
}

