package com.devconnect.DevConnect.service;

import com.devconnect.DevConnect.dto.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.DeveloperResponse;
import com.devconnect.DevConnect.dto.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.UpdateDeveloperRequest;

import java.util.List;

public interface DeveloperService {

    public List<DeveloperResponse> getAllDevelopers();

    public DeveloperResponse getDeveloperById(Long developerId);

    public List<DeveloperResponse> getDevelopersBySkill(String skill);

    public DeveloperResponse createDeveloper(CreateDeveloperRequest request);

    public DeveloperResponse updateDeveloper(Long developerId, UpdateDeveloperRequest request);

    public DeveloperResponse patchDeveloper(Long developerId, PatchDeveloperRequest request);

    public DeveloperResponse getDeveloperByEmail(String email);

    public DeveloperResponse getDeveloperByPhone(String phoneNo);
}
