package com.algoforge.security;

import java.io.IOException;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import com.algoforge.dtos.ApiError;

import io.jsonwebtoken.JwtException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import tools.jackson.databind.json.JsonMapper;

@Component
@RequiredArgsConstructor
public class AuthEntryPointJwt implements AuthenticationEntryPoint {

    private final JsonMapper mapper;

    @Override
    public void commence(
            HttpServletRequest request,
            HttpServletResponse response,
            AuthenticationException exception)
            throws IOException {

        if (response.isCommitted()) {
            return;
        }

        boolean invalidToken =
                exception instanceof BadCredentialsException
                && exception.getCause() instanceof JwtException;

        response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
        response.setContentType(MediaType.APPLICATION_JSON_VALUE);
        response.setHeader(
            HttpHeaders.WWW_AUTHENTICATE,
            invalidToken
                ? "Bearer error=\"invalid_token\""
                : "Bearer"
        );

        ApiError apiError = new ApiError(
            HttpStatus.UNAUTHORIZED.value(),
            HttpStatus.UNAUTHORIZED.getReasonPhrase(),
            invalidToken
                ? "Invalid or expired bearer token"
                : "Authentication required",
            request.getRequestURI()
        );

        mapper.writeValue(response.getOutputStream(), apiError);
    }
}
