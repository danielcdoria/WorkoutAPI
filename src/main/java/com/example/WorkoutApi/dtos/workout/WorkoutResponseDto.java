package com.example.WorkoutApi.dtos.workout;

import com.example.WorkoutApi.models.Workout;

public class WorkoutResponseDto {
    private Long id;
    private String name;
    private Workout.Type type;
    private int durationMinutes;
    private int calories;
    private String date;

    public WorkoutResponseDto(Long id,
                              String name,
                              Workout.Type type,
                              int durationMinutes,
                              int calories,
                              String date){
        this.id = id;
        this.name = name;
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.calories = calories;
        this.date = date;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public Workout.Type getType() {
        return type;
    }

    public String getDate() {
        return date;
    }

    public int getCalories() {
        return calories;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

}
