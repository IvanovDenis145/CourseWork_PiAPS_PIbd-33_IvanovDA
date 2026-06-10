package org.example.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@EnableWebSecurity
public class SecurityConfiguration {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final UserDetailsService userDetailsService;

    public SecurityConfiguration(JwtAuthenticationFilter jwtAuthenticationFilter,
                                 UserDetailsService userDetailsService) {
        this.jwtAuthenticationFilter = jwtAuthenticationFilter;
        this.userDetailsService = userDetailsService;
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())
                .cors(cors -> cors.configure(http))
                .authorizeHttpRequests(auth -> auth
                        // статические ресурсы и SPA
                        .requestMatchers("/", "/index.html", "/static/**", "/assets/**", "/manifest.json", "/favicon.ico").permitAll()
                        // аутентификация
                        .requestMatchers(Constants.API_URL + "/auth/**").permitAll()
                        // отчёты доступны только ADMIN и DIRECTOR
                        .requestMatchers(Constants.API_URL + "/report/**").hasAnyRole("ADMIN", "DIRECTOR")
                        .requestMatchers(Constants.API_URL + "/tender/**").hasAnyRole("ADMIN", "DIRECTOR", "MANAGER")
                        // все GET-запросы к API доступны всем (включая DIRECTOR)
                        .requestMatchers(HttpMethod.GET, Constants.API_URL + "/**").permitAll()
                        // управление пользователями только для ADMIN
                        .requestMatchers(Constants.API_URL + "/user/**").hasRole("ADMIN")
                        .requestMatchers(HttpMethod.PUT, Constants.API_URL + "/purchase-request/*/status").hasAnyRole("ADMIN", "DIRECTOR")
                        .requestMatchers(HttpMethod.PUT, Constants.API_URL + "/purchase-plan/*/status").hasAnyRole("ADMIN", "DIRECTOR")
                        // все остальные запросы (POST/PUT/DELETE) требуют ADMIN или MANAGER
                        .anyRequest().hasAnyRole("ADMIN", "MANAGER")
                )
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .authenticationProvider(authenticationProvider())
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }

    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider authProvider = new DaoAuthenticationProvider();
        authProvider.setUserDetailsService(userDetailsService);
        authProvider.setPasswordEncoder(passwordEncoder());
        return authProvider;
    }

    @Bean
    public AuthenticationManager authenticationManager(AuthenticationConfiguration config) throws Exception {
        return config.getAuthenticationManager();
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}