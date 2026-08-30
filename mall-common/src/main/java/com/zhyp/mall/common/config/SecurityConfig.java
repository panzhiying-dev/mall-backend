package com.zhyp.mall.common.config;

import com.zhyp.mall.common.security.JwtAuthenticationFilter;
import com.zhyp.mall.common.security.SecurityExceptionHandler;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

@Configuration
@RequiredArgsConstructor
public class SecurityConfig {

    private final JwtAuthenticationFilter jwtAuthenticationFilter;
    private final SecurityExceptionHandler securityExceptionHandler;

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

        http
                // REST API 不使用 CSRF
                .csrf(csrf -> csrf.disable())

                // JWT 无状态认证，不使用 Session
                .sessionManagement(session -> session.sessionCreationPolicy(SessionCreationPolicy.STATELESS))

                // 统一处理 401 / 403
                .exceptionHandling(exception -> exception.authenticationEntryPoint(securityExceptionHandler).accessDeniedHandler(securityExceptionHandler))

                // 请求权限
                .authorizeHttpRequests(auth -> auth

                        // 注册
                        .requestMatchers("/api/users").permitAll()

                        // 登录
                        .requestMatchers("/api/auth/login").permitAll()
                        // 刷新token
                        .requestMatchers("/api/auth/refresh").permitAll()

                        // 其他接口必须登录
                        .anyRequest().authenticated())

                // JWT Filter
                .addFilterBefore(jwtAuthenticationFilter, UsernamePasswordAuthenticationFilter.class);

        return http.build();
    }
}