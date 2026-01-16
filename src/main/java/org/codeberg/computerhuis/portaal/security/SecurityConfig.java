package org.codeberg.computerhuis.portaal.security;

import lombok.val;
import org.springframework.boot.security.autoconfigure.actuate.web.servlet.EndpointRequest;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.JdbcUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import javax.sql.DataSource;

@Configuration
@EnableWebSecurity
class SecurityConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(final HttpSecurity httpSecurity, final DataSource dataSource) throws Exception {

        // Enable Content Security Policy
        httpSecurity.headers(headers -> headers.contentSecurityPolicy(contentSecurityPolicy -> contentSecurityPolicy.policyDirectives("default-src 'self'; img-src 'self' data:")));

        httpSecurity.authorizeHttpRequests(auth -> auth

            .requestMatchers(EndpointRequest.toAnyEndpoint()).permitAll()
            .requestMatchers("/favicon.ico", "/css/**", "/javascript/**", "/icons/**", "/images/**", "/login/**").permitAll()

            .requestMatchers("/login/**").permitAll()
            .anyRequest().authenticated()
        );

        httpSecurity.formLogin(form -> form
            .loginPage("/login")
            .defaultSuccessUrl("/", true)
            .permitAll()
            .failureUrl("/login?error=true")
        );

        httpSecurity.logout(logout -> logout
            .logoutUrl("/logout")
            .logoutSuccessUrl("/login?logout=true")
            .invalidateHttpSession(true)
            .deleteCookies("JSESSIONID")
        );

        return httpSecurity.build();
    }

    @Bean
    public UserDetailsService jdbcUserDetailsService(final DataSource dataSource) {
        val manager = new JdbcUserDetailsManager(dataSource);

        // Default queries if your table names differ:
        manager.setUsersByUsernameQuery(
            "SELECT id, passhash, CASE WHEN unregistered IS NULL THEN 'true' else 'false' END AS enabled FROM persons WHERE id = ?"
        );
        manager.setAuthoritiesByUsernameQuery(
            "SELECT person_id, authority FROM person_roles WHERE person_id = ?"
        );

        return manager;
    }

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }
}
