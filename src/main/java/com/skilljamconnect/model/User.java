package com.skilljamconnect.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    private String fullName;
    private String bio;

    @Enumerated(EnumType.STRING)
    private Role role;  // LEARNER, MENTOR, ADMIN

    @ElementCollection
    private List<String> skills;

    @ElementCollection
    private List<String> learningGoals;

    private String domain;
    private boolean available;

    public enum Role { LEARNER, MENTOR, ADMIN }

    // Getters and setters omitted for brevity — use Lombok @Data in production
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String hash) { this.passwordHash = hash; }
    public String getFullName() { return fullName; }
    public void setFullName(String name) { this.fullName = name; }
    public Role getRole() { return role; }
    public void setRole(Role role) { this.role = role; }
    public List<String> getSkills() { return skills; }
    public void setSkills(List<String> skills) { this.skills = skills; }
    public List<String> getLearningGoals() { return learningGoals; }
    public void setLearningGoals(List<String> goals) { this.learningGoals = goals; }
    public String getDomain() { return domain; }
    public void setDomain(String domain) { this.domain = domain; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }
}
