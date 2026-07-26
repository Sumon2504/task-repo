package com.cognizant.uams.entity;

import com.cognizant.uams.enums.Role;
import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer userId;

    @Column(nullable = false, unique = true)
    private String username;

    @Column(nullable = false)
    private String password;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private Role role;

    // NEW: To store the real-world name for Admin, Registrar, and Faculty dashboards
    @Column(nullable = false)
    private String fullName;

    // NEW: Enforces the mandatory password change for newly created IT accounts
    @Column(nullable = false)
    private boolean isFirstLogin = true;

    // Existing Student Link
    @OneToOne
    @JoinColumn(name = "student_id", referencedColumnName = "studentId", nullable = true)
    private Student student;

    // --- Getters and Setters ---
    public Integer getUserId() { return userId; }
    public void setUserId(Integer userId) { this.userId = userId; }

    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }

    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }

    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public boolean isFirstLogin() { return isFirstLogin; }
    public void setFirstLogin(boolean firstLogin) { isFirstLogin = firstLogin; }

    public Student getStudent() { return student; }
    public void setStudent(Student student) { this.student = student; }
}