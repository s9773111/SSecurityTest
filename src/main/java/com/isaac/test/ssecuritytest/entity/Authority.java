package com.isaac.test.ssecuritytest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "authority")
public class Authority {


    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 45)
    private String name;

    @JoinColumn(name = "user", nullable = false)
    @ManyToOne
    private User user;


    public Authority(Integer id, String name, User user) {
        this.id = id;
        this.name = name;
        this.user = user;
    }

    public Authority() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User getUser() {
        return user;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
