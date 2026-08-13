package com.example.WorkoutApi.dtos.workout;

import com.example.WorkoutApi.models.Workout;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class WorkoutRequestDto {
    @NotBlank(message = "Name cannot be blank")
    private String name;
    @NotNull(message = "Type cannot be null")
    private Workout.Type type;
    @Positive(message = "Duration minutes must be greater than 0")
    private int durationMinutes;
    @Positive(message = "Calories must be greater than 0")
    private int calories;
    @NotBlank(message = "Date cannot be blank")
    private String date;

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public int getCalories() {
        return calories;
    }

    public String getDate() {
        return date;
    }

    public Workout.Type getType() {
        return type;
    }

    public String getName() {
        return name;
    }
}
