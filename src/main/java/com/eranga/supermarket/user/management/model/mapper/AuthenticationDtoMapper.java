package com.eranga.supermarket.user.management.model.mapper;

import com.eranga.supermarket.user.management.model.dto.AuthenticationDto;
import com.eranga.supermarket.securit.starter.model.dto.AppUserDto;
import com.eranga.supermarket.securit.starter.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class AuthenticationDtoMapper {

    private final JwtService jwtService;

    public AuthenticationDto mapAuthenticationDto(AppUserDto appUserDto){
        return AuthenticationDto.builder()
                .accessToken(jwtService.generateAccessToken(appUserDto))
                .build();
    }
}
