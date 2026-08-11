package com.springboot.bank.config;

import com.springboot.bank.service.MyUserSecurityService;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configurers.AbstractHttpConfigurer;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
@RequiredArgsConstructor
public class SecurityConfig {
    private final MyUserSecurityService myUserSecurityService;
    private final JwtFilter jwtFilter;
    private static final String ADMIN = "ADMIN";
    private static final String EMPLOYEE = "EMPLOYEE";
    private static final String CUSTOMER = "CUSTOMER";

    @Bean
    public SecurityFilterChain securedFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(AbstractHttpConfigurer::disable)

                .authorizeHttpRequests(authorize -> authorize

                        // PUBLIC ENDPOINTS
                        .requestMatchers(HttpMethod.OPTIONS, "/**").permitAll()
                        .requestMatchers("/api/auth/login").permitAll()

                        // Registration
                        .requestMatchers(HttpMethod.POST, "/api/account/register").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/customer/customer-register/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/employee/register/**").permitAll()
                        .requestMatchers(HttpMethod.POST, "/api/branch/register/**").permitAll()

                        // Public lookup/reference data
                        .requestMatchers("/api/loan-type/get/all/**").permitAll()
                        .requestMatchers("/api/document/**").hasAuthority(EMPLOYEE)

                        // ADMIN
                        .requestMatchers("/api/admin/**").hasAuthority(ADMIN)

                        // EMPLOYEE
                        .requestMatchers("/api/employee/**").hasAnyAuthority(EMPLOYEE, ADMIN)
                        .requestMatchers("/api/loan-approval/**").hasAnyAuthority(EMPLOYEE, ADMIN)
                        .requestMatchers("/api/loan-application/**").hasAnyAuthority(EMPLOYEE, ADMIN, CUSTOMER)
                         
                        // CUSTOMER
                        .requestMatchers("/api/customer/**").hasAnyAuthority(CUSTOMER, EMPLOYEE, ADMIN)
                        .requestMatchers("/api/account/**").hasAnyAuthority(CUSTOMER, EMPLOYEE, ADMIN)
                        .requestMatchers("/api/transaction/**").hasAnyAuthority(CUSTOMER, EMPLOYEE, ADMIN)
                        .requestMatchers("/api/branch/**").hasAnyAuthority(EMPLOYEE, ADMIN)

                         
                        .anyRequest().authenticated()
                )

                .addFilterBefore(jwtFilter, UsernamePasswordAuthenticationFilter.class)
                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    @Bean
    public PasswordEncoder getEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public AuthenticationProvider authProvider(){
        DaoAuthenticationProvider dao = new DaoAuthenticationProvider(myUserSecurityService);
        dao.setPasswordEncoder(getEncoder());
        return dao;
    }
}
