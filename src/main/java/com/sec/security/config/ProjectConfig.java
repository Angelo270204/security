package com.sec.security.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class ProjectConfig {

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http)
            throws Exception {
        http.httpBasic(Customizer.withDefaults());
        http.csrf(crsf->crsf.disable());

        http.authorizeHttpRequests(
                c -> c.requestMatchers( "/a/b/**").authenticated()     
            .anyRequest().permitAll()
        );

        return http.build();
    }

}
