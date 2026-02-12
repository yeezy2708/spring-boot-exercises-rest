# Spring Boot Security with HTTP Basic Authentication

This project demonstrates how to configure Spring Security in a Spring Boot application using a modern SecurityFilterChain configuration. It secures all HTTP endpoints using HTTP Basic authentication, defines an in-memory user with a BCrypt-encoded password, and explains the authentication workflow from request to authorization.

The security configuration is implemented using a @Configuration class that defines three main beans: SecurityFilterChain, UserDetailsService, and PasswordEncoder. The SecurityFilterChain configures how HTTP requests are secured. CSRF protection is disabled for simplicity, all HTTP requests require authentication, and HTTP Basic authentication is enabled as the authentication mechanism.

```java
package com.yahyacodes.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        return http
                .csrf(AbstractHttpConfigurer::disable)
                .authorizeHttpRequests(auth -> {
                    auth
                            .requestMatchers(HttpMethod.OPTIONS).authenticated()
                            .anyRequest()
                            .authenticated();
                })
                .httpBasic(Customizer.withDefaults())
                .build();
    }

    @Bean
    public UserDetailsService userDetailsService(
            PasswordEncoder passwordEncoder
    ) {
        UserDetails userDetails = User.builder()
                .username("yahyacodes")
                .password(passwordEncoder.encode("password"))
                .roles("ADMIN")
                .build();
        return new InMemoryUserDetailsManager(userDetails);
    }

    @Bean
    public PasswordEncoder bCryptPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
```

When the application starts, Spring Boot registers the configured SecurityFilterChain, ensuring every HTTP request passes through Spring Security before reaching controllers. Since all endpoints require authentication, unauthenticated requests receive a 401 Unauthorized response. With HTTP Basic authentication, the client sends Base64-encoded credentials, which Spring Security validates using the AuthenticationManager and UserDetailsService.

In this setup, an in-memory user (`yahyacodes`) is stored with a BCrypt-encoded password. If the credentials match, authentication succeeds and access is granted; otherwise, a 401 response is returned. BCrypt securely hashes passwords to protect against brute-force attacks. This configuration is ideal for development and learning, while production systems typically use databases, JWT, OAuth2, or external identity providers with more advanced authorization features.

