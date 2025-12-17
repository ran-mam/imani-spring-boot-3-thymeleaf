package com.back.test.conf;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class AuthFailureHandlerImpl implements AuthenticationFailureHandler {

    private String errorMessage = null;

	@Override
    public void onAuthenticationFailure(HttpServletRequest request,
                                        HttpServletResponse response,
                                        AuthenticationException exception)
            throws IOException, ServletException {

        if (exception instanceof LockedException) {
            errorMessage = "Your account is locked.";
        } else if (exception instanceof DisabledException) {
            errorMessage = "Your account is disabled.";
        } else if (exception instanceof BadCredentialsException) {
            errorMessage = "Invalid email or password.";
        } else if (exception instanceof InternalAuthenticationServiceException) {
            errorMessage = "Email is required.";
        }

        response.sendRedirect("/login?error=" + errorMessage.replace(" ", "+"));
    }
}