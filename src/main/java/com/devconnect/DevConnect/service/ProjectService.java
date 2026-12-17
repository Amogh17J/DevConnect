package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;

import java.util.List;

// Section 4 (Complete service logic and mapping): Service interface for Project operations using DTO contracts
public interface ProjectService {

    // Section 4: Creates a new project from CreateProjectRequest and returns ProjectResponse
    ProjectResponse createProject(CreateProjectRequest request);

    // Section 4: Returns all projects mapped to ProjectResponse DTOs
    List<ProjectResponse> getAllProjects();

    // Section 4: Finds a project by ID and returns ProjectResponse (or null if not found)
    ProjectResponse getProjectById(Long id);

    // Section 4: Searches projects by skill and returns matching ProjectResponse DTOs
    List<ProjectResponse> getProjectsBySkill(String skill);

    // Section 4: Finds projects where the given developerId is the owner or a member
    List<ProjectResponse> getProjectsByDeveloper(Long developerId);

    // Section 4: Performs full update (PUT) on an existing project while preserving projectId and createdAt
    ProjectResponse updateProject(Long id, UpdateProjectRequest request);

    // Section 4: Performs partial update (PATCH) on an existing project, keeping omitted/null fields unchanged
    ProjectResponse patchProject(Long id, PatchProjectRequest request);
}
