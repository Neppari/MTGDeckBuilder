package com.deckmanager.api.controller;

import com.deckmanager.api.controller.payloads.UserPayload;
import com.deckmanager.api.dto.UserDto;
import com.deckmanager.api.services.UserService;
import com.deckmanager.api.endpoints.UserEndpoints;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(UserEndpoints.BASE)
public class UserController {

    // TODO: Inside the server and client, add a api filter that reads the Authorization header Bearer token and reads the sub (userid)
    // this id needs to be mapped to the objects stored in the database so we are sure who is able to access a given resource

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping(UserEndpoints.CREATE)
    public UserDto createUser(@RequestBody UserPayload payload) {

        // TODO: If access token is missing / invalid, return 401 Unauthorized

        userService.createUser(payload.getUser());


        // TODO: Return the created user from the database
        return new UserDto();
    }

    @DeleteMapping(UserEndpoints.DELETE)
    public void deleteUser(@PathVariable String userId) {
     
        userService.deleteUser(userId);
    }

    @GetMapping("/{userId}")
    public UserDto getUser(@PathVariable String userId) {
        return userService.getUser(userId);
    }
}
