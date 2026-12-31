package com.project.fitness.Controller;

import com.project.fitness.Service.ActivityService;
import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/activities")
@RequiredArgsConstructor

public class ActivityController {

    private final ActivityService activityService;


    @PostMapping
    public ResponseEntity<ActivityResponse> trackActivity(
            @RequestBody ActivityRequest activityRequest,
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                activityService.trackService(activityRequest, userId)
        );
    }

    @GetMapping
    public ResponseEntity<List<ActivityResponse>> getUserActivities(
            Authentication authentication) {

        String userId = authentication.getName();

        return ResponseEntity.ok(
                activityService.getUserActivities(userId)
        );
    }
}
