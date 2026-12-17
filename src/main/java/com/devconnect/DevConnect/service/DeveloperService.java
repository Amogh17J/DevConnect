package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.DeveloperResponse;
import com.devconnect.DevConnect.dto.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.UpdateDeveloperRequest;

import java.util.List;

// Section 4 (Complete service logic and mapping): Service interface updated to use request/response DTO contracts
public interface DeveloperService {

    // Section 4: Returns all developers mapped to response DTOs
    public List<DeveloperResponse> getAllDevelopers();

    // Section 4: Finds a developer by ID and returns a response DTO (or null if not found)
    public DeveloperResponse getDeveloperById(Long developerId);

    // Section 4: Finds developers matching a skill and returns response DTOs
    public List<DeveloperResponse> getDevelopersBySkill(String skill);

    // Section 4: Converts CreateDeveloperRequest into a Developer entity, saves it, and returns DeveloperResponse
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request);

    // Section 4: Performs full update (PUT) on an existing developer using UpdateDeveloperRequest
    public DeveloperResponse updateDeveloper(Long developerId, UpdateDeveloperRequest request);

    // Section 4: Performs partial update (PATCH) on an existing developer using PatchDeveloperRequest
    public DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request);

    // Section 4: Looks up a developer by email and returns a response DTO
    public DeveloperResponse getDeveloperByEmail(String email);

    // Section 4: Looks up a developer by phone number and returns a response DTO
    public DeveloperResponse getDeveloperByPhone(String phoneNo);
}
