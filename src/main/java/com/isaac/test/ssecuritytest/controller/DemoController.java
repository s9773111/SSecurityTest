package com.isaac.test.ssecuritytest.controller;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class DemoController {
    @GetMapping("/hello")
    public String hello(Authentication authentication) {
        // 原始寫法
        // return "Hello World!";

        // 顯示登入者
        String  username = authentication.getName();
        return username + "登入成功！這是你的 Hello World!";
    }

    @GetMapping("/info")
    @ResponseBody
    public String productInfo(@AuthenticationPrincipal UserDetails userDetails) {
        String currentUserName = (userDetails != null) ? userDetails.getUsername() : "Anonymous";
        return "some product info, currentUser is:"  + currentUserName;
    }
}
