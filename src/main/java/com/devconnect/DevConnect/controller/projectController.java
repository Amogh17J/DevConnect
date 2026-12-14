package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;
import com.devconnect.DevConnect.model.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class projectController {

    private List<Project> projects = new ArrayList<>();
    private Long nextId = 1L;

    @PostMapping
    public ProjectResponse create(@RequestBody CreateProjectRequest request) {
        Project project = new Project();
        project.setProjectId(nextId);
        nextId++;
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setSkills(request.getSkills());
        project.setOwnerId(request.getOwnerId());
        project.setGithubUrl(request.getGithubUrl());
        project.setMembers(request.getMembers());
        projects.add(project);
        return toResponse(project);
    }

    @GetMapping("/search")
    public List<ProjectResponse> getProjectBySkills(@RequestParam String skill) {
        List<ProjectResponse> result = new ArrayList<>();

        for (Project project : projects) {
            if (project.getSkills() != null && project.getSkills().contains(skill)) {
                result.add(toResponse(project));
            }
        }

        return result;
    }

    @GetMapping("/{id}")
    public ProjectResponse getProjectById(@PathVariable Long id) {
        for (Project project : projects) {
            if (project.getProjectId().equals(id)) {
                return toResponse(project);
            }
        }

        return null;
    }

    @PutMapping("/{id}")
    public ProjectResponse updateProject(@PathVariable Long id, @RequestBody UpdateProjectRequest request) {
        for (Project project : projects) {
            if (project.getProjectId().equals(id)) {
                project.setProjectTitle(request.getProjectTitle());
                project.setDescription(request.getDescription());
                project.setSkills(request.getSkills());
                project.setOwnerId(request.getOwnerId());
                project.setGithubUrl(request.getGithubUrl());
                project.setMembers(request.getMembers());
                return toResponse(project);
            }
        }

        return null;
    }

    @PatchMapping("/{id}")
    public ProjectResponse patchProject(@PathVariable Long id, @RequestBody PatchProjectRequest request) {
        for (Project project : projects) {
            if (project.getProjectId().equals(id)) {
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
        }

        return null;
    }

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


    @PutMapping("/{id}")
    public ProjectResponse updateProject(@PathVariable Long id, @RequestBody UpdateProjectRequest request) {
        for (Project project : projects) {
            if (project.getProjectId().equals(id)) {
                project.setProjectTitle(request.getProjectTitle());
                project.setDescription(request.getDescription());
                project.setSkills(request.getSkills());
                project.setOwnerId(request.getOwnerId());
                project.setGithubUrl(request.getGithubUrl());
                project.setMembers(request.getMembers());
                return toResponse(project);
            }
        }

        return null;
    }

    @PatchMapping("/{id}")
    public ProjectResponse patchProject(@PathVariable Long id, @RequestBody PatchProjectRequest request) {
        for (Project project : projects) {
            if (project.getProjectId().equals(id)) {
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
        }

        return null;
    }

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