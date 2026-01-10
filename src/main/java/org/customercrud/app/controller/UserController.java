package org.customercrud.app.controller;

import org.customercrud.app.dto.UserDTO;
import org.customercrud.app.service.UserService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserController {
    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/user")
    public ResponseEntity registerCustomer(@RequestBody UserDTO userDTO) {
        userService.registerCustomer(userDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body("Successful");
    }
}
