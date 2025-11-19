package com.deckmanager.api.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import com.deckmanager.api.dto.UserDto;

@Service
public class UserService {

    private static final Logger LOGGER = LoggerFactory.getLogger(UserService.class);

    public void createUser(UserDto user) {

        LOGGER.info("Creating user..");
        // TODO: Add user to db

        System.out.println(user.toString());

        LOGGER.info("User created successfully.");
    }

    public void deleteUser(String userId) {

        LOGGER.info("Deleting user..");

        System.out.println(userId);

        LOGGER.info("User deleted successfully.");
    }

    public UserDto getUser(String userId) {

        LOGGER.info("Getting user..");

        System.out.println("User ID: " + userId);

        LOGGER.info("User retrieved successfully.");
        return new UserDto();
    }
    
}
