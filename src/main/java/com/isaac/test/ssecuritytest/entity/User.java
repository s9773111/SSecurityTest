package com.isaac.test.ssecuritytest.entity;

import com.isaac.test.ssecuritytest.constant.PasswordEncoderType;
import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "`user`")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 45) // 對應 VARCHAR(45) NOT NULL
    private String username;

    @Column(nullable = false)
    private String password;

    // 本範例使用 BCryptPasswordEncoder和
    // SCryptPasswordEncoder
    @Enumerated(EnumType.STRING)
    @Column(name = "password_encoder_type")
    private PasswordEncoderType passwordEncoderType;

    @OneToMany(mappedBy="user", fetch=FetchType.EAGER)
    private List<Authority> authorities;

    public User(Integer id, String username, String password, List<Authority> authorities) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.authorities = authorities;
    }

    public User() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public List<Authority> getAuthorities() {
        return authorities;
    }

    public void setAuthorities(List<Authority> authorities) {
        this.authorities = authorities;
    }

    public PasswordEncoderType getPasswordEncoderType() {
        return passwordEncoderType;
    }

    public void setPasswordEncoderType(PasswordEncoderType passwordEncoderType) {
        this.passwordEncoderType = passwordEncoderType;
    }
}
