package com.devconnect.DevConnect.controller;

import com.devconnect.DevConnect.dto.CreateDeveloperRequest;
import com.devconnect.DevConnect.dto.DeveloperResponse;
import com.devconnect.DevConnect.dto.PatchDeveloperRequest;
import com.devconnect.DevConnect.dto.UpdateDeveloperRequest;
import com.devconnect.DevConnect.service.DeveloperService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/v1/developers")
@RestController
public class DeveloperController {

    DeveloperService developerService;

    public DeveloperController(DeveloperService developerService) {
        this.developerService = developerService;
    }

    // Section 3 & 4 (DTO contracts & service delegation): Returns list of DeveloperResponse DTOs
    @GetMapping
    public List<DeveloperResponse> getDevelopers() {
        return developerService.getAllDevelopers();
    }

    // Section 3 & 4 (DTO contracts & service delegation): Returns DeveloperResponse DTO by ID (404 if not found)
    @GetMapping("/{id}")
    public ResponseEntity<DeveloperResponse> getDeveloper(@PathVariable Long id) {
        DeveloperResponse response = developerService.getDeveloperById(id);
        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(response);
    }

    // Section 3 & 4 (DTO contracts & service delegation): Searches developers by skill and returns DeveloperResponse DTOs
    @GetMapping("/search")
    public List<DeveloperResponse> getDeveloperBySkill(
            @RequestParam String skill,
            @RequestParam(required = false) String name,
            @RequestParam(defaultValue = "10") int count) {
        return developerService.getDevelopersBySkill(skill);
    }

    // Section 3 & 4 (DTO contracts & service delegation): Accepts CreateDeveloperRequest and returns 201 CREATED with DeveloperResponse (or 409 CONFLICT on duplicate email/phone)
    @PostMapping
    public ResponseEntity<DeveloperResponse> createDeveloper(@RequestBody CreateDeveloperRequest request) {
        DeveloperResponse newDeveloper = developerService.createDeveloper(request);

        if (newDeveloper == null) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(newDeveloper);
    }

    // Section 3 & 4 (DTO contracts & service delegation): Full update (PUT) using UpdateDeveloperRequest
    @PutMapping("/{id}")
    public ResponseEntity<DeveloperResponse> updateDeveloper(
            @PathVariable Long id,
            @RequestBody UpdateDeveloperRequest request) {
        DeveloperResponse updated = developerService.updateDeveloper(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }

    // Section 3 & 4 (DTO contracts & service delegation): Partial update (PATCH) using PatchDeveloperRequest
    @PatchMapping("/{id}")
    public ResponseEntity<DeveloperResponse> patchDeveloper(
            @PathVariable Long id,
            @RequestBody PatchDeveloperRequest request) {
        DeveloperResponse updated = developerService.patchDeveloper(id, request);
        if (updated == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }
        return ResponseEntity.ok(updated);
    }
}
