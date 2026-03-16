package com.example.Bai4.config;

import com.example.Bai4.service.AccountService;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

@Configuration
public class SecurityConfig {

    private final AccountService accountService;

    public SecurityConfig(AccountService accountService) {
        this.accountService = accountService;
    }

    @Bean
    public BCryptPasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        http
                .authorizeHttpRequests(auth -> auth

                        // ADMIN ONLY
                        .requestMatchers(
                                "/products/add",
                                "/products/edit/**",
                                "/products/delete/**",

                                "/categories/add",
                                "/categories/edit/**",
                                "/categories/delete/**"
                        ).hasRole("ADMIN")

                        // ADMIN + USER
                        .requestMatchers(
                                "/products/**",
                                "/categories/**"
                        ).hasAnyRole("ADMIN","USER")

                        .anyRequest().authenticated()
                )

                .formLogin(form -> form
                        .loginPage("/login")
                        .permitAll()
                )

                // TRANG LỖI 403
                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/403")
                )

                .logout(logout -> logout
                        .logoutSuccessUrl("/login?logout")
                        .permitAll()
                );

        return http.build();
    }

}