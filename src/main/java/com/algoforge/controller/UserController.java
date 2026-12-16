package com.algoforge.controller;

import com.algoforge.dtos.AuthReq;
import com.algoforge.dtos.AuthResp;
import com.algoforge.dtos.RegisterReq;
import com.algoforge.service.UserService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {
    private final UserService userService;

    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void register(@Valid @RequestBody RegisterReq request) {
        userService.register(request);
    }

    @PostMapping("/signin")
    public AuthResp signIn(@Valid @RequestBody AuthReq request) {
        return userService.signIn(request);
    }
}
