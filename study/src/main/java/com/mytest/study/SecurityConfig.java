package com.mytest.study;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.servlet.util.matcher.PathPatternRequestMatcher;

@EnableWebSecurity
@Configuration
public class SecurityConfig {
    @Bean
    SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests((authorizeHttpRequests) -> 
                authorizeHttpRequests
                .requestMatchers("/**").permitAll())
            .formLogin((formLogin) -> formLogin
                .loginPage("/user/login")
                .defaultSuccessUrl("/"))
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

//Spring Security가 내부적으로 조립한 인증 총괄 객체(AuthenticationManager)를 
// 스프링 컨테이너 빈으로 꺼내어 외부(컨트롤러, 서비스, 커스텀 필터 등)에 노출

// AuthenticationConfiguration이 모아 둔 AuthenticationProvider들
// (예: DaoAuthenticationProvider, UserDetailsService, PasswordEncoder 기반)을 바탕으로 
// 실제 인증을 수행할 AuthenticationManager를 주입받을 수 있게 등록