package org.example.microuserservice.security;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
@Slf4j
@RequiredArgsConstructor
public class SecurityConfig {

    private final CookieBearerTokenResolver cookieBearerTokenResolver;
    private final CustomAuthenticationEntryPoint customAuthenticationEntryPoint;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
            http
                    .csrf(csrf -> csrf.disable())
                    .authorizeHttpRequests(auth -> auth
                            .requestMatchers("/user/**")
                            .authenticated()
                            .anyRequest()
                            .permitAll()
                    )
                    .oauth2ResourceServer(oauth2 -> oauth2
                            .bearerTokenResolver(cookieBearerTokenResolver)
                            .jwt(Customizer.withDefaults())
                    )
                    .exceptionHandling(exceptions -> exceptions
                            .authenticationEntryPoint(customAuthenticationEntryPoint)
                    );

            return http.build();
    }
}