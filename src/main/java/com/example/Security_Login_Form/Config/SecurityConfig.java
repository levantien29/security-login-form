package com.example.Security_Login_Form.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity(debug = true)
public class SecurityConfig {
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.authorizeHttpRequests(auth -> auth
                .requestMatchers("/", "/home", "/public/**", "/css/**", "/js/**").permitAll()
                .requestMatchers("/admin/**").hasRole("ADMIN")
                .requestMatchers("/manager/**").hasRole("MANAGER")
                .requestMatchers("/api/read/**").hasAuthority("READ_DATA")
                .requestMatchers("/api/write/**").hasAuthority("WRITE_DATA")
                .requestMatchers("/api/delete/**").hasAuthority("DELETE_DATA")
                .anyRequest().authenticated())

                .formLogin(form -> form
                        .loginPage("/login")
                        .loginProcessingUrl("/login")
                        .defaultSuccessUrl("/dashboard", true)
                        .failureUrl("/login?error=true")
                        .usernameParameter("email")
                        .passwordParameter("password")
                        .permitAll())

                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/login?logout")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
                        .clearAuthentication(true)
                        .permitAll())

                .sessionManagement( session -> session
                        .maximumSessions(1)
                        .maxSessionsPreventsLogin(false)
                        .expiredUrl("/login?expired=true"))

                .exceptionHandling(ex -> ex
                        .accessDeniedPage("/access_denied"));
        return http.build();
    }
    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    @Bean
    public InMemoryUserDetailsManager userDetailsManager() {
        UserDetails user = User.builder()
                .username("user@demo.com")
                .password(passwordEncoder().encode("user123"))
                .roles("USER")
                .authorities("READ_DATA")
                .build();

        UserDetails admin = User.builder()
                .username("admin@demo.com")
                .password(passwordEncoder().encode("admin123"))
                .roles("ADMIN")
                .authorities("READ_DATA", "WRITE_DATA", "DELETE_DATA", "ADMIN_ACCESS")
                .build();

        UserDetails manager = User.builder()
                .username("manager@demo.com")
                .password(passwordEncoder().encode("manager123"))
                .roles("MANAGER", "USER") // ROLE_MANAGER + ROLE_USER
                .authorities("READ_DATA", "WRITE_DATA", "MANAGER_USER")
                .build();

        UserDetails guest = User.builder()
                .username("guest@demo.com")
                .password(passwordEncoder().encode("guest123"))
                .roles("GUEST")
                .authorities("READ_DATA")
                .build();

        return new InMemoryUserDetailsManager(user, admin, manager, guest);
    }

}
