package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.CreateProjectRequest;
import com.devconnect.DevConnect.dto.PatchProjectRequest;
import com.devconnect.DevConnect.dto.ProjectResponse;
import com.devconnect.DevConnect.dto.UpdateProjectRequest;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Project;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.ProjectRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.ProjectService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProjectServiceImpl implements ProjectService {

    private final ProjectRepository projectRepository;
    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public ProjectServiceImpl(
            ProjectRepository projectRepository,
            DeveloperRepository developerRepository,
            SkillRepository skillRepository) {
        this.projectRepository = projectRepository;
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public ProjectResponse createProject(CreateProjectRequest request) {
        if (request.getProjectTitle() != null && !request.getProjectTitle().trim().isEmpty()) {
            if (projectRepository.existsByProjectTitleIgnoreCase(request.getProjectTitle().trim())) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Project title already exists");
            }
        }

        Project project = new Project();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubUrl(request.getGithubUrl());

        if (request.getOwnerId() != null) {
            Optional<Developer> ownerOptional = developerRepository.findById(request.getOwnerId());
            if (ownerOptional.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner developer not found");
            }
            project.setOwner(ownerOptional.get());
        }

        List<Skill> skillList = resolveSkills(request.getSkills());
        project.setSkills(skillList);

        List<Developer> memberList = resolveMembers(request.getMembers());
        project.setMembers(memberList);

        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject);
    }

    @Override
    public List<ProjectResponse> getAllProjects() {
        List<Project> projects = projectRepository.findAll();
        List<ProjectResponse> result = new ArrayList<>();
        for (int i = 0; i < projects.size(); i++) {
            Project project = projects.get(i);
            result.add(toResponse(project));
        }
        return result;
    }

    @Override
    public ProjectResponse getProjectById(Long id) {
        Optional<Project> optionalProject = projectRepository.findById(id);
        if (optionalProject.isEmpty()) {
            return null;
        }
        return toResponse(optionalProject.get());
    }

    @Override
    public List<ProjectResponse> getProjectsBySkill(String skill) {
        List<ProjectResponse> result = new ArrayList<>();
        if (skill == null || skill.trim().isEmpty()) {
            return result;
        }
        List<Project> projects = projectRepository.findBySkillName(skill.trim());
        for (int i = 0; i < projects.size(); i++) {
            Project project = projects.get(i);
            result.add(toResponse(project));
        }
        return result;
    }

    @Override
    public List<ProjectResponse> getProjectsByDeveloper(Long developerId) {
        if (!developerRepository.existsById(developerId)) {
            return null;
        }
        List<Project> projects = projectRepository.findByDeveloperId(developerId);
        List<ProjectResponse> result = new ArrayList<>();
        for (int i = 0; i < projects.size(); i++) {
            Project project = projects.get(i);
            result.add(toResponse(project));
        }
        return result;
    }

    @Override
    public ProjectResponse updateProject(Long id, UpdateProjectRequest request) {
        Optional<Project> optionalProject = projectRepository.findById(id);
        if (optionalProject.isEmpty()) {
            return null;
        }

        Project project = optionalProject.get();
        project.setProjectTitle(request.getProjectTitle());
        project.setDescription(request.getDescription());
        project.setGithubUrl(request.getGithubUrl());

        if (request.getOwnerId() != null) {
            Optional<Developer> ownerOptional = developerRepository.findById(request.getOwnerId());
            if (ownerOptional.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner developer not found");
            }
            project.setOwner(ownerOptional.get());
        } else {
            project.setOwner(null);
        }

        List<Skill> skillList = resolveSkills(request.getSkills());
        project.setSkills(skillList);

        List<Developer> memberList = resolveMembers(request.getMembers());
        project.setMembers(memberList);

        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject);
    }

    @Override
    public ProjectResponse patchProject(Long id, PatchProjectRequest request) {
        Optional<Project> optionalProject = projectRepository.findById(id);
        if (optionalProject.isEmpty()) {
            return null;
        }

        Project project = optionalProject.get();
        if (request.getProjectTitle() != null) {
            project.setProjectTitle(request.getProjectTitle());
        }
        if (request.getDescription() != null) {
            project.setDescription(request.getDescription());
        }
        if (request.getSkills() != null) {
            List<Skill> skillList = resolveSkills(request.getSkills());
            project.setSkills(skillList);
        }
        if (request.getOwnerId() != null) {
            Optional<Developer> ownerOptional = developerRepository.findById(request.getOwnerId());
            if (ownerOptional.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Owner developer not found");
            }
            project.setOwner(ownerOptional.get());
        }
        if (request.getGithubUrl() != null) {
            project.setGithubUrl(request.getGithubUrl());
        }
        if (request.getMembers() != null) {
            List<Developer> memberList = resolveMembers(request.getMembers());
            project.setMembers(memberList);
        }

        Project savedProject = projectRepository.save(project);
        return toResponse(savedProject);
    }

    private List<Skill> resolveSkills(List<String> skillNames) {
        List<Skill> skillList = new ArrayList<>();
        if (skillNames == null) {
            return skillList;
        }
        for (int i = 0; i < skillNames.size(); i++) {
            String rawName = skillNames.get(i);
            if (rawName == null) {
                continue;
            }
            String trimmedName = rawName.trim();
            if (trimmedName.isEmpty()) {
                continue;
            }
            Optional<Skill> existingSkill = skillRepository.findByNameIgnoreCase(trimmedName);
            Skill skillEntity;
            if (existingSkill.isPresent()) {
                skillEntity = existingSkill.get();
            } else {
                Skill newSkill = new Skill();
                newSkill.setName(trimmedName);
                skillEntity = skillRepository.save(newSkill);
            }
            boolean alreadyAdded = false;
            for (int j = 0; j < skillList.size(); j++) {
                if (skillList.get(j).getId().equals(skillEntity.getId())) {
                    alreadyAdded = true;
                    break;
                }
            }
            if (!alreadyAdded) {
                skillList.add(skillEntity);
            }
        }
        return skillList;
    }

    private List<Developer> resolveMembers(List<Long> memberIds) {
        List<Developer> memberList = new ArrayList<>();
        if (memberIds == null) {
            return memberList;
        }
        for (int i = 0; i < memberIds.size(); i++) {
            Long memberId = memberIds.get(i);
            if (memberId == null) {
                continue;
            }
            Optional<Developer> memberOptional = developerRepository.findById(memberId);
            if (memberOptional.isEmpty()) {
                throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Member developer not found");
            }
            Developer memberEntity = memberOptional.get();
            boolean alreadyAdded = false;
            for (int j = 0; j < memberList.size(); j++) {
                if (memberList.get(j).getId().equals(memberEntity.getId())) {
                    alreadyAdded = true;
                    break;
                }
            }
            if (!alreadyAdded) {
                memberList.add(memberEntity);
            }
        }
        return memberList;
    }

    private ProjectResponse toResponse(Project project) {
        ProjectResponse response = new ProjectResponse();
        response.setProjectId(project.getProjectId());
        response.setProjectTitle(project.getProjectTitle());
        response.setDescription(project.getDescription());
        response.setGithubUrl(project.getGithubUrl());
        response.setCreatedAt(project.getCreatedAt());

        if (project.getOwner() != null) {
            response.setOwnerId(project.getOwner().getId());
        } else {
            response.setOwnerId(null);
        }

        List<String> skillNames = new ArrayList<>();
        if (project.getSkills() != null) {
            for (int i = 0; i < project.getSkills().size(); i++) {
                Skill skill = project.getSkills().get(i);
                skillNames.add(skill.getName());
            }
        }
        response.setSkills(skillNames);

        List<Long> memberIds = new ArrayList<>();
        if (project.getMembers() != null) {
            for (int i = 0; i < project.getMembers().size(); i++) {
                Developer member = project.getMembers().get(i);
                memberIds.add(member.getId());
            }
        }
        response.setMembers(memberIds);

        return response;
    }
}
