package com.eranga.supermarket.user.management.service;

import com.eranga.supermarket.user.management.model.dto.AuthenticationDto;
import com.eranga.supermarket.securit.starter.model.dto.AppUserDto;
import jakarta.servlet.http.HttpServletRequest;

public interface AuthenticationService {

    AuthenticationDto register(AppUserDto appUserDto);
    AuthenticationDto authenticate(AppUserDto appUserDto);
    AuthenticationDto refreshToken(HttpServletRequest request);
}
