package com.isaac.test.ssecuritytest.service;

import com.isaac.test.ssecuritytest.entity.User;
import com.isaac.test.ssecuritytest.repository.UserRepository;
import com.isaac.test.ssecuritytest.security.CustomUserDetails;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

// 在db中維護自定義用戶訊息
//@Service
public class CustomUserDetailsService implements UserDetailsService {

    //@Autowired
    private UserRepository userRepository;

    @Override
    public CustomUserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // 使用 .orElseThrow 處理找不到使用者的情況
        User user = userRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Username" + username + "is invalid!!"));

//        if (user == null) {
//            throw new UsernameNotFoundException("Username" + username + "is invalid!!");
//        }

        return new CustomUserDetails(user);
    }
}
