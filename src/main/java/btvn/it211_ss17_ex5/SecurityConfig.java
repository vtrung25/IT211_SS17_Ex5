package btvn.it211_ss17_ex5;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity(securedEnabled = true)
public class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                .csrf(csrf -> csrf.disable())

                .sessionManagement(session -> session
                        .sessionCreationPolicy(SessionCreationPolicy.STATELESS)
                )

                .authorizeHttpRequests(auth -> auth
                        // API public
                        .requestMatchers("/api/auth/**").permitAll()
                        .requestMatchers("/api/public/**").permitAll()
                        .requestMatchers("/api/leaderboard").permitAll()

                        // API của PLAYER
                        .requestMatchers("/api/games/play/**")
                        .hasAnyRole("PLAYER", "GAME_MODERATOR", "ADMIN")

                        .requestMatchers("/api/items/buy/**")
                        .hasAnyRole("PLAYER", "GAME_MODERATOR", "ADMIN")

                        .requestMatchers("/api/comments/**")
                        .hasAnyRole("PLAYER", "GAME_MODERATOR", "ADMIN")

                        .requestMatchers("/api/profile/**")
                        .authenticated()

                        // API của MODERATOR
                        .requestMatchers("/api/moderator/**")
                        .hasAnyRole("GAME_MODERATOR", "ADMIN")

                        // API của ADMIN
                        .requestMatchers("/api/admin/**")
                        .hasRole("ADMIN")

                        // Còn lại phải đăng nhập
                        .anyRequest().authenticated()
                )

                .httpBasic(basic -> {});

        return http.build();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return new InMemoryUserDetailsManager(
                User.withUsername("player")
                        .password("{noop}123456")
                        .roles("PLAYER")
                        .build(),

                User.withUsername("moderator")
                        .password("{noop}123456")
                        .roles("GAME_MODERATOR")
                        .build(),

                User.withUsername("admin")
                        .password("{noop}123456")
                        .roles("ADMIN", "GAME_MODERATOR", "PLAYER")
                        .build()
        );
    }
}