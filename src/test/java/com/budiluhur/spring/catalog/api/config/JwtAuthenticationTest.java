package com.budiluhur.spring.catalog.api.config;

import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;

import java.nio.charset.StandardCharsets;
import java.util.Base64;

import static org.assertj.core.api.Assertions.assertThat;

class JwtAuthenticationTest {
    private static final String TEST_SECRET = Base64.getEncoder().encodeToString(
            "0123456789abcdef0123456789abcdef".getBytes(StandardCharsets.UTF_8));

    @AfterEach
    void clearSecurityContext() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void generatedTokenIsValidAndContainsUsername() {
        JwtUtils jwtUtils = new JwtUtils(TEST_SECRET);
        String token = jwtUtils.generateToken("admin");

        assertThat(jwtUtils.isTokenValid(token)).isTrue();
        assertThat(jwtUtils.extractUsername(token)).isEqualTo("admin");
    }

    @Test
    void filterAuthenticatesValidBearerToken() throws Exception {
        JwtUtils jwtUtils = new JwtUtils(TEST_SECRET);
        String token = jwtUtils.generateToken("admin");
        JwtAuthenticationFilter filter = new JwtAuthenticationFilter(jwtUtils);
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader("Authorization", "Bearer " + token);
        FilterChain chain = (servletRequest, servletResponse) -> { };

        filter.doFilter(request, response, chain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNotNull();
        assertThat(SecurityContextHolder.getContext().getAuthentication().getPrincipal()).isEqualTo("admin");
    }

    @Test
    void filterDoesNotAuthenticateInvalidBearerToken() throws Exception {
        JwtUtils jwtUtils = new JwtUtils(TEST_SECRET);
        JwtAuthenticationFilter filter = new JwtAuthenticationFilter(jwtUtils);
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        request.addHeader("Authorization", "Bearer invalid-token");
        FilterChain chain = (servletRequest, servletResponse) -> { };

        filter.doFilter(request, response, chain);

        assertThat(SecurityContextHolder.getContext().getAuthentication()).isNull();
    }
}
