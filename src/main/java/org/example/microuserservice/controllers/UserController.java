package org.example.microuserservice.controllers;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.microuserservice.dto.global.DefaultSuccessResponse;
import org.example.microuserservice.dto.personalInfoDTO.PersonalInfoRequest;
import org.example.microuserservice.services.UserService;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.UUID;

@RestController
@RequestMapping("/user")
@RequiredArgsConstructor
@Validated
public class UserController {
    private final UserService userService;

    @PostMapping("/accept-profile")
    public DefaultSuccessResponse getUser(@Valid @RequestBody PersonalInfoRequest request, @AuthenticationPrincipal Jwt jwt) {
        userService.acceptUserProfile(request, UUID.fromString(jwt.getSubject()));

        return new DefaultSuccessResponse();
    }
}
