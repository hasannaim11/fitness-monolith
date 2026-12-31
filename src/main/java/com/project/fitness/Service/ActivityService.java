package com.project.fitness.Service;

import com.project.fitness.Repository.ActivityRespository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.dto.ActivityRequest;
import com.project.fitness.dto.ActivityResponse;
import com.project.fitness.model.Activity;
import com.project.fitness.model.user;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ActivityService {

    private final ActivityRespository activityRespository;
    private final UserRepository userRepository;


    public ActivityResponse trackService(ActivityRequest activityRequest, String userId){
        user User = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("Invalid user: " + userId));
        Activity activity = Activity.builder()
                .user(User)
                .type(activityRequest.getType())
                .duration(activityRequest.getDuration())
                .caloriesBurned(activityRequest.getCaloriesBurned())
                .startTime(activityRequest.getStartTime())
                .additionalMeterics(activityRequest.getAdditionalMeterics())
                .build();
        Activity savedActivity = activityRespository.save(activity);
        return mapToResponse(savedActivity);
    }

    private ActivityResponse mapToResponse(Activity savedActivity) {
        ActivityResponse response = new ActivityResponse();
        response.setId(savedActivity.getId());
        response.setUserId(savedActivity.getUser().getId());
        response.setType(savedActivity.getType());
        response.setDuration(savedActivity.getDuration());
        response.setCaloriesBurned(savedActivity.getCaloriesBurned());
        response.setStartTime(savedActivity.getStartTime());
        response.setCreatedAt(savedActivity.getCreatedAt());
        response.setUpdateAt(savedActivity.getUpdateAt());
        return response;
    }


    public List<ActivityResponse> getUserActivities(String userId) {
        List<Activity> activityList = activityRespository.findByUser_Id(userId);
        return activityList.stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());

    }
}

