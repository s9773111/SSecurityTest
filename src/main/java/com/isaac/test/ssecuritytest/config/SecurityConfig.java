package com.isaac.test.ssecuritytest.config;

import com.isaac.test.ssecuritytest.security.AuthenticationProviderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

import java.security.Security;

/**
 * 115/4/8 自定義
 * 115/5/4 新增測試自定義認證流程
 */
@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // 注入自訂的驗證邏輯
//    @Autowired
//    private AuthenticationProviderService authenticationProvider;

    // 配置 1: 定義誰能進網頁
    @Bean
    public SecurityFilterChain filterChain(HttpSecurity http) throws Exception {

        // 新增自訂義認證
        // .defaultSuccessUrl: 登入成功後是否要『強制』導向該頁面
//        http
//            .authorizeHttpRequests(auth -> auth
//                .anyRequest().authenticated()
//            )
//            .formLogin(form -> form
//                .defaultSuccessUrl("/index", true)
//                .permitAll()
//            )
//            .authenticationProvider(authenticationProvider);
//
//        return http.build();


        // Spring原預設方法(非自定義) 4/8
        http
            .authorizeHttpRequests(auth -> auth
                    .anyRequest().authenticated() // 所有請求都要登入
            )
            // 1.開啟表單登入 (給瀏覽器用)
            .formLogin(Customizer.withDefaults()) // 使用預設登入頁面
            // 2.開啟基礎認證 (postman不會看到html原始碼)
            .httpBasic(Customizer.withDefaults());

        return http.build();
    }

    // 配置 2: 自定義帳號 -> ch2 HTTP認證, 內存
    // 備註：若要從DB比對帳號，此要註解掉
    @Bean
    public UserDetailsService userDetailsService() {
        // 使用 {noop} 表示密碼不加密
        UserDetails user = User.withUsername("isaac")
                .password("{noop}1234")
                .roles("USER")
                .build();
        return new InMemoryUserDetailsManager(user);
    }

    // 密碼加密器的 Bean 依然可以保留
    // 初始化密碼編碼器
//    @Bean
//    public BCryptPasswordEncoder bCryptPasswordEncoder() {
//        return new BCryptPasswordEncoder();
//    }
//
//    @Bean
//    public SCryptPasswordEncoder sCryptPasswordEncoder() {
//        return SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8();
//    }
}
