package com.eranga.supermarket.user.management.controller;

import com.eranga.supermarket.user.management.model.dto.AuthenticationDto;
import com.eranga.supermarket.user.management.service.AuthenticationService;
import com.eranga.supermarket.securit.starter.model.dto.AppUserDto;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("auth")
@RequiredArgsConstructor
public class AuthenticationController {

    private final AuthenticationService authenticationService;

    @PostMapping("/register")
    public AuthenticationDto register(@RequestBody AppUserDto appUserDto) {
        return this.authenticationService.register(appUserDto);
    }

    @PostMapping("/login")
    public AuthenticationDto authenticate(@RequestBody AppUserDto appUserDto) {
        return authenticationService.authenticate(appUserDto);
    }
}
