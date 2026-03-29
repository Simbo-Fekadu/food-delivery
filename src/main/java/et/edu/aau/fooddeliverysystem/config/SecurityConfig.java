package et.edu.aau.fooddeliverysystem.config;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
// AuthenticationProvider registration removed — Spring Boot will pick up UserDetailsService + PasswordEncoder
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.beans.factory.annotation.Autowired;
import et.edu.aau.fooddeliverysystem.service.CustomerUserDetailsService;
import org.springframework.security.config.Customizer;

@Configuration
public class SecurityConfig {
        @Autowired
        private CustomerUserDetailsService customerUserDetailsService;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
                .csrf(csrf->csrf.disable())
                .authorizeHttpRequests(auth-> auth
                        .requestMatchers(
                                "/swagger-ui/**",
                                "/v3/api-docs/**"
                        ).permitAll()
                                                .requestMatchers("/orders/**").authenticated()
                                                .anyRequest().permitAll()
                );
        // Use HTTP Basic for API authentication (simple demo). For production use stronger mechanisms.
        http.httpBasic(Customizer.withDefaults());
        return http.build();
    }

        @Bean
        public PasswordEncoder passwordEncoder() {
                return new BCryptPasswordEncoder();
        }

        @Bean
        public org.springframework.security.core.userdetails.UserDetailsService userDetailsService() {
                return customerUserDetailsService;
        }

        // No explicit DaoAuthenticationProvider bean: Spring Boot will auto-configure an AuthenticationProvider
}
