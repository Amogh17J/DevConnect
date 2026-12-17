package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

// Section 4 (Complete service logic and mapping): Service implementation holding project storage and entity-DTO mapping
@Service
public class ProjectServiceImpl implements ProjectService {

    // Section 4: Moved project storage from controller into service layer
    private final Map<Long, Project> projectStore = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    // Section 4: Converts CreateProjectRequest to Project entity, assigns server ID, stores it, and returns ProjectResponse
    @Override
    public ProjectResponse createProject(CreateProjectRequest request) {
        Project project = new Project();
        project.setProjectId(nextId.getAndIncrement());
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setSkills(request.getSkills());
        project.setOwnerId(request.getOwnerId());
        project.setGithubUrl(request.getGithubUrl());
        project.setMembers(request.getMembers());
        projectStore.put(project.getProjectId(), project);
        return toResponse(project);
    }

    // Section 4: Returns all stored projects mapped to ProjectResponse DTOs
    @Override
    public List<ProjectResponse> getAllProjects() {
        List<ProjectResponse> result = new ArrayList<>();
        for (Project project : projectStore.values()) {
            result.add(toResponse(project));
        }
        return result;
    }

    // Section 4: Looks up a project by ID and maps it to ProjectResponse (or returns null if missing)
    @Override
    public ProjectResponse getProjectById(Long id) {
        Project project = projectStore.get(id);
        if (project == null) {
            return null;
        }
        return toResponse(project);
    }

    // Section 4: Filters projects by skill and maps matching entities to ProjectResponse DTOs
    @Override
    public List<ProjectResponse> getProjectsBySkill(String skill) {
        List<ProjectResponse> result = new ArrayList<>();
        for (Project project : projectStore.values()) {
            if (project.getSkills() != null && project.getSkills().contains(skill)) {
                result.add(toResponse(project));
            }
        }
        return result;
    }

    // Section 4: Finds all projects where developerId is either the ownerId or listed in members
    @Override
    public List<ProjectResponse> getProjectsByDeveloper(Long developerId) {
        List<ProjectResponse> result = new ArrayList<>();
        for (Project project : projectStore.values()) {
            boolean isOwner = developerId.equals(project.getOwnerId());
            boolean isMember = project.getMembers() != null && project.getMembers().contains(developerId);
            if (isOwner || isMember) {
                result.add(toResponse(project));
            }
        }
        return result;
    }

    // Section 4: Full update (PUT) replaces all updatable fields while preserving projectId and createdAt
    @Override
    public ProjectResponse updateProject(Long id, UpdateProjectRequest request) {
        Project project = projectStore.get(id);
        if (project == null) {
            return null;
        }
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setSkills(request.getSkills());
        project.setOwnerId(request.getOwnerId());
        project.setGithubUrl(request.getGithubUrl());
        project.setMembers(request.getMembers());
        return toResponse(project);
    }

    // Section 4: Partial update (PATCH) applies only non-null fields and leaves omitted/null fields unchanged
    @Override
    public ProjectResponse patchProject(Long id, PatchProjectRequest request) {
        Project project = projectStore.get(id);
        if (project == null) {
            return null;
        }
        if (request.getProjectTitle() != null) {
            project.setProjectTitle(request.getProjectTitle());
        }
        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }
        if (request.getSkills() != null) {
            project.setSkills(request.getSkills());
        }
        if (request.getOwnerId() != null) {
            project.setOwnerId(request.getOwnerId());
        }
        if (request.getGithubUrl() != null) {
            project.setGithubUrl(request.getGithubUrl());
        }
        if (request.getMembers() != null) {
            project.setMembers(request.getMembers());
        }
        return toResponse(project);
    }

    // Section 4: Maps a Project entity into a ProjectResponse DTO inside the service layer
    private ProjectResponse toResponse(Project project) {
        ProjectResponse response = new ProjectResponse();
        response.setProjectId(project.getProjectId());
        response.setProjectTitle(project.getProjectTitle());
        response.setDescription(project.getDescription());
        response.setSkills(project.getSkills());
        response.setOwnerId(project.getOwnerId());
        response.setGithubUrl(project.getGithubUrl());
        response.setMembers(project.getMembers());
        response.setCreatedAt(project.getCreatedAt());
        return response;
    }
}
