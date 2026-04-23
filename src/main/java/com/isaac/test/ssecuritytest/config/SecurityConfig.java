package com.isaac.test.ssecuritytest.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.security.Security;

/**
 * 115/4/8 自定義
 */
@Configuration
public class SecurityConfig {
    // 配置 1: 定義誰能進網頁
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {
        http
            .authorizeHttpRequests(auth -> auth
                    .anyRequest().authenticated() // 所有請求都要登入
            )
            // 1.開啟表單登入 (給瀏覽器用)
            .formLogin(Customizer.withDefaults()) // 使用預設登入頁面
            // 2.開啟基礎認證
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // 配置 2: 自定義帳號
    @Bean
    public UserDetailsService userDetailsService() {
        // 使用 {noop} 表示密碼不加密
        UserDetails user = User.withUsername("isaac")
                .password("{noop}1234")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }
}
