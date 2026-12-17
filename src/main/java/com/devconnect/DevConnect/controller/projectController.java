package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/projects")
public class projectController {

    // Section 4 (Complete service logic and mapping): Injects ProjectService so controller holds no persistence or mapping logic
    private final ProjectService projectService;

    // Section 4: Constructor injection for ProjectService
    public projectController(ProjectService projectService) {
        this.projectService = projectService;
    }

    // Section 3 & 4: Creates a project from CreateProjectRequest and returns 201 CREATED with ProjectResponse
    @PostMapping
    public ResponseEntity<ProjectResponse> create(@RequestBody CreateProjectRequest request) {
        ProjectResponse created = projectService.createProject(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    // Section 4: Lists all projects via ProjectService
    @GetMapping
    public List<ProjectResponse> getAllProjects() {
        return projectService.getAllProjects();
    }

    // Section 4: Searches projects by skill via ProjectService
    @GetMapping("/search")
    public List<ProjectResponse> getProjectBySkills(@RequestParam String skill) {
        return projectService.getProjectsBySkill(skill);
    }

    // Section 4: Retrieves projects for a given developer (owner or member) via ProjectService
    @GetMapping("/developer/{developerId}")
    public List<ProjectResponse> getProjectsByDeveloper(@PathVariable Long developerId) {
        return projectService.getProjectsByDeveloper(developerId);
    }

    // Section 4: Retrieves a project by ID via ProjectService (returns 404 if not found)
    @GetMapping("/{id}")
    public ResponseEntity<ProjectResponse> getProjectById(@PathVariable Long id) {
        ProjectResponse response = projectService.getProjectById(id);
        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(response);
    }

    // Section 3 & 4: Full update (PUT) delegated to ProjectService
    @PutMapping("/{id}")
    public ResponseEntity<ProjectResponse> updateProject(
            @PathVariable Long id,
            @RequestBody UpdateProjectRequest request) {
        ProjectResponse updated = projectService.updateProject(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    // Section 3 & 4: Partial update (PATCH) delegated to ProjectService
    @PatchMapping("/{id}")
    public ResponseEntity<ProjectResponse> patchProject(
            @PathVariable Long id,
            @RequestBody PatchProjectRequest request) {
        ProjectResponse updated = projectService.patchProject(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }
}
