package com.example.WorkoutApi.controller;

import com.example.WorkoutApi.dtos.workout.WorkoutRequestDto;
import com.example.WorkoutApi.dtos.workout.WorkoutResponseDto;
import com.example.WorkoutApi.models.Workout;
import com.example.WorkoutApi.service.WorkoutService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class WorkoutController {
    private final WorkoutService service;
    public WorkoutController(WorkoutService service){
        this.service = service;
    }

    @GetMapping("/workouts")
    public ResponseEntity<List<WorkoutResponseDto>> list(){
        return ResponseEntity.ok(service.list());
    }

    @PostMapping("/workouts")
    public ResponseEntity<WorkoutResponseDto> createWorkout(@Valid @RequestBody WorkoutRequestDto dto){
        return ResponseEntity.status(201).body(service.createWorkout(dto));
    }

    @GetMapping("/workouts/{id}")
    public ResponseEntity<WorkoutResponseDto> findById(@PathVariable Long id){
        return ResponseEntity.ok(service.findById(id));
    }

    @DeleteMapping("/workouts/{id}")
    public ResponseEntity<String> remove(@PathVariable Long id){
        return ResponseEntity.ok(service.remove(id));
    }

    @GetMapping("/workouts/type")
    public ResponseEntity<List<WorkoutResponseDto>> findByType(@RequestParam Workout.Type type){
        return ResponseEntity.ok(service.findByType(type));
    }

    @GetMapping("/workouts/date")
    public ResponseEntity<List<WorkoutResponseDto>> findByDate(@RequestParam String date){
        return ResponseEntity.ok(service.findByDate(date));
    }
}
