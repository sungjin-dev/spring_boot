package com.myproject.sungjin;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@Configuration
@EnableWebSecurity
@EnableMethodSecurity(prePostEnabled = true)
public class SecurityConfig {

    @Bean
    SecurityFilterChain filterChain(HttpSecurity http)
        throws Exception {
            http
                .authorizeHttpRequests((authorizeHttpRequests              
                 ) -> authorizeHttpRequests
                    .requestMatchers("/**").permitAll()
                )
                .formLogin((formLogin) -> formLogin
                    .loginPage("/user/login")
                    .defaultSuccessUrl("/")  
            )
                .logout((logout) -> logout
                    .logoutRequestMatcher(PathPatternRequestMatcher.withDefaults()
                    .matcher("/user/logout"))
                    .logoutSuccessUrl("/")
                    .invalidateHttpSession(true))
            ;

            return http.build();
        }
        @Bean
        PasswordEncoder passwordEncoder() {
            return new BCryptPasswordEncoder();
        }

        @Bean
        AuthenticationManager authenticationManager(AuthenticationConfiguration
            authenticationConfiguration) throws Exception {
                 return authenticationConfiguration.getAuthenticationManager();   
            }
}

// 1. form이라는 매개변수를 전달
// 2. 전달받은 form 객체의 loginPage()를 실행
// 3. HttpSecurity의 formLogin() 메서드가 람다를 전달받는 구조

// http
//     .설정영역1(객체 -> 객체.세부설정())
//     .설정영역2(객체 -> 객체.세부설정())
//     .설정영역3(객체 -> 객체.세부설정());