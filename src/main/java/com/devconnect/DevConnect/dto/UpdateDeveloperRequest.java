package com.devconnect.DevConnect.dto;

import java.util.List;

// Section 3 (Design DTO contracts): Request DTO for full update (PUT) of a developer; replaces all updatable fields while id and createdAt stay server-controlled
public class UpdateDeveloperRequest {
    // Section 3: Full-update fields that replace existing values on PUT
    private String name;
    private String email;
    private String phoneNumber;
    private String bio;
    private List<String> skills;
    private String linkedInURL;
    private String gitHubURL;

    // Section 3: Default constructor required for JSON deserialization
    public UpdateDeveloperRequest() {
    }

    // Section 3: Getters and setters for full-update fields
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

    public void setSkills(List<String> skills) {
        this.skills = skills;
    }

    public String getLinkedInURL() {
        return linkedInURL;
    }

    public void setLinkedInURL(String linkedInURL) {
        this.linkedInURL = linkedInURL;
    }

    public String getGitHubURL() {
        return gitHubURL;
    }

    public void setGitHubURL(String gitHubURL) {
        this.gitHubURL = gitHubURL;
    }
}
