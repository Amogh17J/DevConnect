package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;

import java.util.List;

public interface ProjectService {

    ProjectResponse createProject(CreateProjectRequest request);

    List<ProjectResponse> getAllProjects();

    ProjectResponse getProjectById(Long id);

    List<ProjectResponse> getProjectsBySkill(String skill);

    List<ProjectResponse> getProjectsByDeveloper(Long developerId);

    ProjectResponse updateProject(Long id, UpdateProjectRequest request);

    ProjectResponse patchProject(Long id, PatchProjectRequest request);
}
