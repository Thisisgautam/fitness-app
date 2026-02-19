package com.fitness.activityservice.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.fitness.activityservice.dto.ActivityRequest;
import com.fitness.activityservice.dto.ActivityResponse;
import com.fitness.activityservice.service.ActivityService;

import lombok.AllArgsConstructor;

@RestController
@RequestMapping("/api/activities")
@AllArgsConstructor
public class AcitvityController {

	private ActivityService activityService;
	
	@PostMapping
	public ResponseEntity<ActivityResponse> trackAcitivity(@RequestBody ActivityRequest activityreq){
		return ResponseEntity.ok(activityService.trackAcitvity(activityreq));
	}
	
	@GetMapping
	public ResponseEntity<List<ActivityResponse>> getAcitivities(@RequestHeader("X-USID") String userId){
		return ResponseEntity.ok(activityService.getAcitivities(userId));
	}
	
	@GetMapping("/{actID}")
	public ResponseEntity<ActivityResponse> getAcitivitybyId(@PathVariable String actID){
		return ResponseEntity.ok(activityService.getAcitivitybyId(actID));
	}
}
