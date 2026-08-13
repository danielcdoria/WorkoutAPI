package com.example.WorkoutApi.models;

import jakarta.persistence.*;

@Entity
public class Workout {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    @Enumerated(EnumType.STRING)
    private Type type;
    private int durationMinutes;
    private int calories;
    private String date;
    @ManyToOne
    private User user;

    public enum Type{
        CARDIO, STRENGTH, FLEXIBILITY
    }

    public Workout(){

    }

    public Workout(String name,
                   Type type,
                   int durationMinutes,
                   int calories,
                   String date){
        this.name = name;
        this.type = type;
        this.durationMinutes = durationMinutes;
        this.calories = calories;
        this.date = date;
    }

    public String getName() {
        return name;
    }

    public Long getId() {
        return id;
    }

    public Type getType() {
        return type;
    }

    public String getDate() {
        return date;
    }

    public User getUser() {
        return user;
    }

    public int getCalories() {
        return calories;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public void setUser(User user) {
        this.user = user;
    }
}
