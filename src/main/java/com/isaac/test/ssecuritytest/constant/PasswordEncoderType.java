package com.isaac.test.ssecuritytest.constant;

import org.jspecify.annotations.Nullable;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.crypto.scrypt.SCryptPasswordEncoder;

// 實作策略模式
// 讓每個 Enum 常數各自持有一個對應的 PasswordEncoder 實作

public enum PasswordEncoderType implements PasswordEncoder{
    // 為每個類型配置對應的實作
    BCRYPT(new BCryptPasswordEncoder()),
    //注意：SCrypt 在新版 Spring Security 中建議使用 .defaultsForSpringSecurity_v5_8() 或自訂參數
    SCRYPT(SCryptPasswordEncoder.defaultsForSpringSecurity_v5_8()),
    NONE(NoOpPasswordEncoder.getInstance());

    private final PasswordEncoder encoder;

    PasswordEncoderType(PasswordEncoder encoder) {
        this.encoder = encoder;
    }

    @Override
    public String encode(CharSequence rawPassword) {
        return this.encoder.encode(rawPassword);
    }


    @Override
    public boolean upgradeEncoding(@Nullable String encodedPassword) {
        return PasswordEncoder.super.upgradeEncoding(encodedPassword);
    }

    /**
     * 實作比對邏輯
     * @param rawPassword 使用者輸入的明文密碼
     * @param encodedPassword 資料庫中加密後的密碼
     */
    @Override
    public boolean matches(@Nullable CharSequence rawpassword, @Nullable String encodedpassword) {
        if (encodedpassword == null || rawpassword == null) {
            return false;
        }
        return this.encoder.matches(rawpassword, encodedpassword);
    }
}
