package com.project.fitness.Service;

import com.project.fitness.Repository.ActivityRespository;
import com.project.fitness.Repository.RecommentationRespository;
import com.project.fitness.Repository.UserRepository;
import com.project.fitness.dto.RecommendationRequest;
import com.project.fitness.model.Activity;
import com.project.fitness.model.Recommendation;
import com.project.fitness.model.user;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class RecommendationService {
    private final RecommentationRespository recommentationRespository;
    private final ActivityRespository activityRespository;
    private final UserRepository userRepository;


    public Recommendation generateRecommendation(RecommendationRequest request) {


       user User = userRepository.findById(request.getUserId())
               .orElseThrow(() -> new RuntimeException("User not found" + request.getUserId()));

        Activity activity = activityRespository.findById(request.getActivityId())
                .orElseThrow(() -> new RuntimeException("Activity not found" + request.getActivityId()));

                Recommendation recommendation = Recommendation.builder()
                        .user(User)
                        .activity(activity)
                        .improvement(request.getImprovement())
                        .suggestions(request.getSuggestions())
                        .safety(request.getSafety())
                        .build();

        return recommentationRespository.save(recommendation);



    }

    public List<Recommendation> getUserRecommendation(String userId) {
        return recommentationRespository.findByUserId(userId);
    }


    public List<Recommendation> getActivityRecommendation(String activityId) {
        return recommentationRespository.findByActivityId(activityId);
    }
}
