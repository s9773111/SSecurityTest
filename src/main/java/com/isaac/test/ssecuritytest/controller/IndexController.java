package com.isaac.test.ssecuritytest.controller;

import com.isaac.test.ssecuritytest.service.HealthRecordService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

// 找頁面, 回傳的字串是 HTML 檔案的名字。
//
@Controller
public class IndexController {
    @Autowired
    private HealthRecordService healthRecordService;

    @GetMapping("/index")
    public String index(Authentication a, Model model) {
        String userName = a.getName();
        model.addAttribute("userName", userName);
        model.addAttribute("healthRecords", healthRecordService.getHealthRecordsByUsername(userName));

        return "index.html";
    }
}
