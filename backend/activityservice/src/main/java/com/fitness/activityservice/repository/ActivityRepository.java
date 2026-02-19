package com.fitness.activityservice.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;


import com.fitness.activityservice.model.Activity;

public interface ActivityRepository extends JpaRepository<Activity, String> {

	List<Activity> getByuserId(String userId);

}
