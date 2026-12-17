package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.DeveloperResponse;
import com.devconnect.DevConnect.dto.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.UpdateDeveloperRequest;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class DeveloperServiceImpl implements DeveloperService {

    private final Map<Long, Developer> developerStore = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong(1);

    // Section 4 (Complete service logic and mapping): Converts all stored Developer entities into DeveloperResponse DTOs
    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        List<DeveloperResponse> responses = new ArrayList<>();
        for (Developer developer : developerStore.values()) {
            responses.add(toResponse(developer));
        }
        return responses;
    }

    // Section 4 (Complete service logic and mapping): Looks up a developer by ID and returns null if missing instead of an empty entity
    @Override
    public DeveloperResponse getDeveloperById(Long developerId) {
        Developer developer = developerStore.get(developerId);
        if (developer == null) {
            return null;
        }
        return toResponse(developer);
    }

    // Section 4 (Complete service logic and mapping): Filters developers by skill safely and maps matches to response DTOs
    @Override
    public List<DeveloperResponse> getDevelopersBySkill(String skill) {
        List<DeveloperResponse> developersWithSkill = new ArrayList<>();

        for (Developer developer : developerStore.values()) {
            if (developer.getSkills() != null && developer.getSkills().contains(skill)) {
                developersWithSkill.add(toResponse(developer));
            }
        }
        return developersWithSkill;
    }

    // Section 4 (Complete service logic and mapping): Maps CreateDeveloperRequest to a new Developer, applies duplicate email/phone rules, assigns server ID, and returns DeveloperResponse
    @Override
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {
        if ((request.getEmail() != null && getDeveloperByEmail(request.getEmail()) != null) ||
                (request.getPhoneNumber() != null && getDeveloperByPhone(request.getPhoneNumber()) != null)) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setId(counter.getAndIncrement());
        newDeveloper.setName(request.getName());
        newDeveloper.setEmail(request.getEmail());
        newDeveloper.setPhoneNumber(request.getPhoneNumber());
        newDeveloper.setBio(request.getBio());
        newDeveloper.setLinkedInURL(request.getLinkedInURL());
        newDeveloper.setGitHubURL(request.getGitHubURL());

        if (request.getSkills() != null) {
            newDeveloper.setSkills(new ArrayList<>(request.getSkills()));
        } else {
            newDeveloper.setSkills(new ArrayList<>());
        }

        developerStore.put(newDeveloper.getId(), newDeveloper);
        return toResponse(newDeveloper);
    }

    // Section 4 (Complete service logic and mapping): Full update (PUT) replaces all updatable fields while preserving existing id and createdAt
    @Override
    public DeveloperResponse updateDeveloper(Long developerId, UpdateDeveloperRequest request) {
        Developer existing = developerStore.get(developerId);
        if (existing == null) {
            return null;
        }

        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhoneNumber(request.getPhoneNumber());
        existing.setBio(request.getBio());
        existing.setLinkedInURL(request.getLinkedInURL());
        existing.setGitHubURL(request.getGitHubURL());
        if (request.getSkills() != null) {
            existing.setSkills(new ArrayList<>(request.getSkills()));
        } else {
            existing.setSkills(null);
        }

        return toResponse(existing);
    }

    // Section 4 (Complete service logic and mapping): Partial update (PATCH) updates only non-null fields and leaves omitted/null fields unchanged
    @Override
    public DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request) {
        Developer existing = developerStore.get(developerId);
        if (existing == null) {
            return null;
        }

        if (request.getName() != null) {
            existing.setName(request.getName());
        }
        if (request.getEmail() != null) {
            existing.setEmail(request.getEmail());
        }
        if (request.getPhoneNumber() != null) {
            existing.setPhoneNumber(request.getPhoneNumber());
        }
        if (request.getBio() != null) {
            existing.setBio(request.getBio());
        }
        if (request.getSkills() != null) {
            existing.setSkills(new ArrayList<>(request.getSkills()));
        }
        if (request.getLinkedInURL() != null) {
            existing.setLinkedInURL(request.getLinkedInURL());
        }
        if (request.getGitHubURL() != null) {
            existing.setGitHubURL(request.getGitHubURL());
        }

        return toResponse(existing);
    }

    // Section 4 (Complete service logic and mapping): Implements email lookup instead of returning null placeholder
    @Override
    public DeveloperResponse getDeveloperByEmail(String email) {
        if (email == null) {
            return null;
        }
        for (Developer developer : developerStore.values()) {
            if (email.equals(developer.getEmail())) {
                return toResponse(developer);
            }
        }
        return null;
    }

    // Section 4 (Complete service logic and mapping): Implements phone lookup instead of returning null placeholder
    @Override
    public DeveloperResponse getDeveloperByPhone(String phoneNo) {
        if (phoneNo == null) {
            return null;
        }
        for (Developer developer : developerStore.values()) {
            if (phoneNo.equals(developer.getPhoneNumber())) {
                return toResponse(developer);
            }
        }
        return null;
    }

    // Section 4 (Complete service logic and mapping): Maps a Developer entity to a DeveloperResponse DTO inside the service layer
    private DeveloperResponse toResponse(Developer developer) {
        DeveloperResponse response = new DeveloperResponse();
        response.setId(developer.getId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setSkills(developer.getSkills());
        response.setLinkedInURL(developer.getLinkedInURL());
        response.setGitHubURL(developer.getGitHubURL());
        response.setCreatedAt(developer.getCreatedAt());
        return response;
    }
}
