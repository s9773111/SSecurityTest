package com.isaac.test.ssecuritytest.security;

import com.isaac.test.ssecuritytest.constant.PasswordEncoderType;
import com.isaac.test.ssecuritytest.service.CustomUserDetailsService;
import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;
import org.springframework.stereotype.Service;

// 實現自定義認證流程 ch5
//@Service
public class AuthenticationProviderService implements AuthenticationProvider {

    //@Autowired
    private CustomUserDetailsService userDetailsService;

//    @Autowired
//    private BCryptPasswordEncoder bCryptPasswordEncoder;
//    @Autowired
//    private SCryptPasswordEncoder sCryptPasswordEncoder;

    @Override
    public @Nullable Authentication authenticate(Authentication authentication) throws AuthenticationException {
        String username = authentication.getName();
        String password = authentication.getCredentials().toString();

        // 基於用戶名從DB中獲取 CustomUserDetails
        CustomUserDetails user = userDetailsService.loadUserByUsername(username);

        // 確保user不為null
        if (user.getUser() == null || user.getUser().getPasswordEncoderType() == null){
            throw new BadCredentialsException("使用者資料異常");
        }
        PasswordEncoderType encoderType = user.getUser().getPasswordEncoderType();

        return checkPassword(user, password, encoderType);
    }

    @Override
    public boolean supports(Class<?> authentication) {
        return UsernamePasswordAuthenticationToken.class.isAssignableFrom(authentication);
    }

    private Authentication checkPassword(CustomUserDetails user, String password, PasswordEncoder encoderType) {
        if (encoderType.matches(password, user.getPassword())) {
            return new UsernamePasswordAuthenticationToken(user.getUsername(), user.getPassword(), user.getAuthorities());
        } else {
            throw new BadCredentialsException("Bad credentials");
        }
    }
}
