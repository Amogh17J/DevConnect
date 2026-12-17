package com.devconnect.DevConnect.model;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Developer {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private List<String> skills;
    private String linkedInURL;
    private String gitHubURL;
    private LocalDateTime createdAt;

    public Developer() {
        this.createdAt = LocalDateTime.now();
    }

    public Developer(String name, String email, String phoneNumber) {
        this.name = name;
        this.email = email;
        this.phoneNumber = phoneNumber;
        this.createdAt = LocalDateTime.now();
        this.skills = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public String getBio() {
        return bio;
    }
    public void setBio(String bio) {
        this.bio = bio;
    }
    public List<String> getSkills() {
        return skills;
    }
    // Section 4 (Service logic & mapping): Added setter so service can map skills list from DTOs
    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    // Section 4 (Service logic & mapping): Added getter/setter for linkedInURL so service can map it from/to DTOs
    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    // Section 4 (Service logic & mapping): Added getter/setter for gitHubURL so service can map it from/to DTOs
    public String getGitHubURL() {
        return gitHubURL;
    }

    public void setGitHubURL(String gitHubURL) {
        this.gitHubURL = gitHubURL;
    }

    // Section 4 (Service logic & mapping): Added getter/setter for createdAt so service can map server-controlled timestamp to response DTO
    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public void addSkills(List<String> skills) {
        if(this.skills == null) {
            this.skills = new ArrayList<>();
        }

        this.skills.addAll(skills);
    }

    public void addSkill(String skill) {
        if(this.skills == null) {
            this.skills = new ArrayList<>();
        }
        this.skills.add(skill);
    }


}
