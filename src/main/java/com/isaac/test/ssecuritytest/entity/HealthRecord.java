package com.isaac.test.ssecuritytest.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "health_record")
public class HealthRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // 這裡記錄是屬於哪個使用者的，之後可以用來做查詢過濾
    @Column(nullable = false, length = 45)
    private String username;

    @Column(nullable = false, length = 45)
    private String name; // 例如：height, weight

    @Column(nullable = false, length = 45)
    private String value; // 例如：170, 60

    // 無參數建構子 (JPA 必備)
    public HealthRecord() {}

    public HealthRecord(Integer id, String username, String name, String value) {
        this.id = id;
        this.username = username;
        this.name = name;
        this.value = value;
    }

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

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getValue() {
        return value;
    }

    public void setValue(String value) {
        this.value = value;
    }
}
