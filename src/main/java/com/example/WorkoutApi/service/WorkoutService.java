package com.example.WorkoutApi.service;

import com.example.WorkoutApi.dtos.workout.WorkoutRequestDto;
import com.example.WorkoutApi.dtos.workout.WorkoutResponseDto;
import com.example.WorkoutApi.models.User;
import com.example.WorkoutApi.models.Workout;
import com.example.WorkoutApi.repositories.UserRepository;
import com.example.WorkoutApi.repositories.WorkoutRepository;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class WorkoutService {
    private final WorkoutRepository repository;
    private final UserRepository userRepository;
    public WorkoutService(WorkoutRepository repository,
                          UserRepository userRepository){
        this.repository = repository;
        this.userRepository = userRepository;
    }

    private User getLoggedUser(){
        String email = SecurityContextHolder.getContext().getAuthentication().getName(); //explicar
        return userRepository.findByEmail(email)
                .orElseThrow(() -> new IllegalArgumentException("User not found."));
    }

    private WorkoutResponseDto convertToDto(Workout workout){
        return new WorkoutResponseDto(
                workout.getId(),
                workout.getName(),
                workout.getType(),
                workout.getDurationMinutes(),
                workout.getCalories(),
                workout.getDate()
        );
    }

    public List<WorkoutResponseDto> list(){
        User user = getLoggedUser();
        return repository.findByUser(user)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public WorkoutResponseDto createWorkout(WorkoutRequestDto dto){
        User user = getLoggedUser();
        Workout workout = new Workout(
                dto.getName(),
                dto.getType(),
                dto.getDurationMinutes(),
                dto.getCalories(),
                dto.getDate()
        );
        workout.setUser(user);
        repository.save(workout);
        return convertToDto(workout);
    }

    public WorkoutResponseDto findById(Long id){
        User user = getLoggedUser();
        Workout workout = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Workout not found."));
        if (!workout.getUser().getId().equals(user.getId())){
            throw new IllegalArgumentException("Acess denied.");
        }
        return convertToDto(workout);
    }

    public String remove(Long id){
        User user = getLoggedUser();
        Workout workout = repository.findById(id)
                        .orElseThrow(() -> new IllegalArgumentException("Workout not found."));
        if (!workout.getUser().getId().equals(user.getId())){
            throw new IllegalArgumentException("Acess denied.");
        }
        repository.delete(workout);
        return "The workout was removed successfully!";
    }

    public List<WorkoutResponseDto> findByType(Workout.Type type){
        User user = getLoggedUser();
        return repository.findByUserAndType(user, type)
                .stream()
                .map(this::convertToDto)
                .toList();
    }

    public List<WorkoutResponseDto> findByDate(String date){
        User user = getLoggedUser();
        return repository.findByUserAndDate(user, date)
                .stream()
                .map(this::convertToDto)
                .toList();
    }
}
