package com.example.WorkoutApi.repositories;

import com.example.WorkoutApi.models.User;
import com.example.WorkoutApi.models.Workout;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface WorkoutRepository extends JpaRepository<Workout, Long> {
    List<Workout> findByUser(User user);
    List<Workout> findByUserAndType(User user, Workout.Type type);
    List<Workout> findByUserAndDate(User user, String date);
}
