package com.fitness.activityservice.service;

import java.util.List;
import java.util.stream.Collectors;

import org.jspecify.annotations.Nullable;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.model.Activity;
import com.fitness.activityservice.repository.ActivityRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ActivityService {
	
	@Autowired
	private ActivityRepository actRepo;

	public ActivityResponse maptoResponse(Activity activity) {
		ActivityResponse response= new ActivityResponse();
		response.setId(activity.getId());
        response.setUserId(activity.getUserId());
        response.setType(activity.getType());
        response.setDuration(activity.getDuration());
        response.setCaloriesBurned(activity.getCaloriesBurned());
        response.setStartTime(activity.getStartTime());
        response.setAdditionalMetrics(activity.getAdditionalMetrics());
        response.setCreatedAt(activity.getCreatedAt());
        response.setUpdatedAt(activity.getUpdatedAt());
        return response;
	}
	public ActivityResponse trackAcitvity(ActivityRequest request) {
		
		Activity activity = Activity.builder()
				.userId(request.getUserId())
                .type(request.getType())
                .duration(request.getDuration())
                .caloriesBurned(request.getCaloriesBurned())
                .startTime(request.getStartTime())
                .additionalMetrics(request.getAdditionalMetrics())
                .build();
		Activity savedActivity = actRepo.save(activity);
		return maptoResponse(savedActivity);
	}
	public List<ActivityResponse> getAcitivities(String userId) {
		
		List<Activity> activityList = actRepo.getByuserId(userId);
		
		return activityList.stream()
				.map(this::maptoResponse)
				.collect(Collectors.toList());
	}
	public  ActivityResponse getAcitivitybyId(String actID) {
		       return actRepo.findById(actID)
		    		  .map(this :: maptoResponse)
		    		  .orElseThrow(()-> new RuntimeException("Activity doesnt exist"));
	}

}
