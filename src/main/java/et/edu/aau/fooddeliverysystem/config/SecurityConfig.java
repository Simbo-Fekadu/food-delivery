package et.edu.aau.fooddeliverysystem.config;

import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth-> auth
                        .requestMatchers(
                                "/swagger-ui/**"
                        ).permitAll()
                        .requestMatchers("/orders/**").permitAll()
                        .anyRequest().permitAll()
                );
        return http.build();
    }
}
