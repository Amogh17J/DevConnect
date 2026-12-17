package com.devconnect.DevConnect.service.Impl;

import com.devconnect.DevConnect.dto.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.DeveloperResponse;
import com.devconnect.DevConnect.dto.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.UpdateDeveloperRequest;
import com.devconnect.DevConnect.model.Developer;
import com.devconnect.DevConnect.model.Skill;
import com.devconnect.DevConnect.repository.DeveloperRepository;
import com.devconnect.DevConnect.repository.SkillRepository;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class DeveloperServiceImpl implements DeveloperService {

    private final DeveloperRepository developerRepository;
    private final SkillRepository skillRepository;

    public DeveloperServiceImpl(DeveloperRepository developerRepository, SkillRepository skillRepository) {
        this.developerRepository = developerRepository;
        this.skillRepository = skillRepository;
    }

    @Override
    public List<DeveloperResponse> getAllDevelopers() {
        List<Developer> developers = developerRepository.findAll();
        List<DeveloperResponse> responses = new ArrayList<>();
        for (int i = 0; i < developers.size(); i++) {
            Developer developer = developers.get(i);
            responses.add(toResponse(developer));
        }
        return responses;
    }

    @Override
    public DeveloperResponse getDeveloperById(Long developerId) {
        Optional<Developer> optionalDeveloper = developerRepository.findById(developerId);
        if (optionalDeveloper.isEmpty()) {
            return null;
        }
        Developer developer = optionalDeveloper.get();
        return toResponse(developer);
    }

    @Override
    public List<DeveloperResponse> getDevelopersBySkill(String skill) {
        List<DeveloperResponse> responses = new ArrayList<>();
        if (skill == null || skill.trim().isEmpty()) {
            return responses;
        }
        List<Developer> developers = developerRepository.findBySkillName(skill.trim());
        for (int i = 0; i < developers.size(); i++) {
            Developer developer = developers.get(i);
            responses.add(toResponse(developer));
        }
        return responses;
    }

    @Override
    public DeveloperResponse createDeveloper(CreateDeveloperRequest request) {
        if (request.getEmail() != null && developerRepository.existsByEmail(request.getEmail())) {
            return null;
        }
        if (request.getPhoneNumber() != null && developerRepository.existsByPhoneNumber(request.getPhoneNumber())) {
            return null;
        }

        Developer newDeveloper = new Developer();
        newDeveloper.setName(request.getName());
        newDeveloper.setEmail(request.getEmail());
        newDeveloper.setPhoneNumber(request.getPhoneNumber());
        newDeveloper.setBio(request.getBio());
        newDeveloper.setLinkedInURL(request.getLinkedInURL());
        newDeveloper.setGitHubURL(request.getGitHubURL());

        List<Skill> skillEntities = resolveSkills(request.getSkills());
        newDeveloper.setSkills(skillEntities);

        Developer savedDeveloper = developerRepository.save(newDeveloper);
        return toResponse(savedDeveloper);
    }

    @Override
    public DeveloperResponse updateDeveloper(Long developerId, UpdateDeveloperRequest request) {
        Optional<Developer> optionalDeveloper = developerRepository.findById(developerId);
        if (optionalDeveloper.isEmpty()) {
            return null;
        }

        if (request.getEmail() != null) {
            Optional<Developer> developerWithEmail = developerRepository.findByEmail(request.getEmail());
            if (developerWithEmail.isPresent() && !developerWithEmail.get().getId().equals(developerId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
            }
        }
        if (request.getPhoneNumber() != null) {
            Optional<Developer> developerWithPhone = developerRepository.findByPhoneNumber(request.getPhoneNumber());
            if (developerWithPhone.isPresent() && !developerWithPhone.get().getId().equals(developerId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
            }
        }

        Developer existing = optionalDeveloper.get();
        existing.setName(request.getName());
        existing.setEmail(request.getEmail());
        existing.setPhoneNumber(request.getPhoneNumber());
        existing.setBio(request.getBio());
        existing.setLinkedInURL(request.getLinkedInURL());
        existing.setGitHubURL(request.getGitHubURL());

        if (request.getSkills() != null) {
            List<Skill> skillEntities = resolveSkills(request.getSkills());
            existing.setSkills(skillEntities);
        } else {
            existing.setSkills(new ArrayList<>());
        }

        Developer savedDeveloper = developerRepository.save(existing);
        return toResponse(savedDeveloper);
    }

    @Override
    public DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request) {
        Optional<Developer> optionalDeveloper = developerRepository.findById(developerId);
        if (optionalDeveloper.isEmpty()) {
            return null;
        }

        if (request.getEmail() != null) {
            Optional<Developer> developerWithEmail = developerRepository.findByEmail(request.getEmail());
            if (developerWithEmail.isPresent() && !developerWithEmail.get().getId().equals(developerId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exists");
            }
        }
        if (request.getPhoneNumber() != null) {
            Optional<Developer> developerWithPhone = developerRepository.findByPhoneNumber(request.getPhoneNumber());
            if (developerWithPhone.isPresent() && !developerWithPhone.get().getId().equals(developerId)) {
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Phone number already exists");
            }
        }

        Developer existing = optionalDeveloper.get();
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
            List<Skill> skillEntities = resolveSkills(request.getSkills());
            existing.setSkills(skillEntities);
        }
        if (request.getLinkedInURL() != null) {
            existing.setLinkedInURL(request.getLinkedInURL());
        }
        if (request.getGitHubURL() != null) {
            existing.setGitHubURL(request.getGitHubURL());
        }

        Developer savedDeveloper = developerRepository.save(existing);
        return toResponse(savedDeveloper);
    }

    @Override
    public DeveloperResponse getDeveloperByEmail(String email) {
        if (email == null) {
            return null;
        }
        Optional<Developer> optionalDeveloper = developerRepository.findByEmail(email);
        if (optionalDeveloper.isEmpty()) {
            return null;
        }
        return toResponse(optionalDeveloper.get());
    }

    @Override
    public DeveloperResponse getDeveloperByPhone(String phoneNo) {
        if (phoneNo == null) {
            return null;
        }
        Optional<Developer> optionalDeveloper = developerRepository.findByPhoneNumber(phoneNo);
        if (optionalDeveloper.isEmpty()) {
            return null;
        }
        return toResponse(optionalDeveloper.get());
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

    private DeveloperResponse toResponse(Developer developer) {
        DeveloperResponse response = new DeveloperResponse();
        response.setId(developer.getId());
        response.setName(developer.getName());
        response.setEmail(developer.getEmail());
        response.setPhoneNumber(developer.getPhoneNumber());
        response.setBio(developer.getBio());
        response.setLinkedInURL(developer.getLinkedInURL());
        response.setGitHubURL(developer.getGitHubURL());
        response.setCreatedAt(developer.getCreatedAt());

        List<String> skillNames = new ArrayList<>();
        if (developer.getSkills() != null) {
            for (int i = 0; i < developer.getSkills().size(); i++) {
                Skill skill = developer.getSkills().get(i);
                skillNames.add(skill.getName());
            }
        }
        response.setSkills(skillNames);

        return response;
    }
}
