package com.microservices.order_service.application.components;

import java.io.IOException;
import static java.lang.Math.log;
import java.util.Base64;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.microservices.order_service.domain.model.User;
import com.microservices.order_service.infra.persistence.repository.UserRepository;

import at.favre.lib.crypto.bcrypt.BCrypt;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
public class FilterAuth extends OncePerRequestFilter {

    private final UserRepository userRepository;

    public FilterAuth(UserRepository userRepository) {
        this.userRepository = userRepository;

    }

    @Override
    protected void doFilterInternal(
            HttpServletRequest request,
            HttpServletResponse response,
            FilterChain filterChain)
            throws ServletException, IOException {

        String path = request.getServletPath();

        if (path.startsWith("/User") || path.startsWith("/swagger-ui") || path.startsWith("/v3/api-docs")) {
            log.info("This path is not permitted.");
            filterChain.doFilter(request, response);
            return;
        }

        String authorization = request.getHeader("Authorization");

        if (authorization == null || !authorization.startsWith("Basic ")) {
            log.warn("Invalid or missing Authorization header. Expected Basic authentication.");
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "User not authorized");
            return;
        }

        String authBase64 = authorization.substring("Basic".length()).trim();

        byte[] authDecode = Base64.getDecoder().decode(authBase64);

        var authString = new String(authDecode);

        String[] credencials = authString.split(":", 2);

        if (credencials.length != 2) {
            log.warn("This credencial is incorrect.");
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "User not authorized");
            return;
        }

        String username = credencials[0];
        String password = credencials[1];

        Optional<User> userFound = userRepository.findByUsername(username);

        if (userFound.isEmpty()) {
            log.warn("The user was not found.");
            response.sendError(HttpStatus.NOT_FOUND.value(), "The user was not found.");
            return;
        }

        var passwordVerify = BCrypt.verifyer().verify(password.toCharArray(), userFound.get().getPassword());

        if (!passwordVerify.verified) {
            log.warn("The passwords do not match.");
            response.sendError(HttpStatus.UNAUTHORIZED.value(), "User not authorized");
            return;
        }

        request.setAttribute("userId", userFound.get().getId());

        filterChain.doFilter(request, response);

    }

}
