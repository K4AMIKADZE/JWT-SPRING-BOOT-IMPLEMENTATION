package com.example.jwt_demo.model;

import com.example.jwt_demo.Role;
import jakarta.persistence.*;


@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String gmail;
    private String password;
    @Enumerated(EnumType.STRING) // store enum name in DB
    private Role role;

    public User(String gmail, String password, Role role) {
        this.gmail = gmail;
        this.password = password;
        this.role = role;

    }

    public User() {

    }

    public Long getId() {
        return id;
    }

    public String getGmail() {
        return gmail;
    }

    public void setGmail(String gmail) {
        this.gmail = gmail;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Role getRole() {
        return role;
    }

    public void setRole(Role role) {
        this.role = role;
    }
}
