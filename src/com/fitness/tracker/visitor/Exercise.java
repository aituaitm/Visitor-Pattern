package com.fitness.tracker.visitor;


import java.util.Objects;


public class Exercise implements Element {
    private final String name;
    private final int durationMinutes;
    private final int caloriesPerMinute;


    public Exercise(String name, int durationMinutes, int caloriesPerMinute) {
        this.name = Objects.requireNonNull(name);
        this.durationMinutes = durationMinutes;
        this.caloriesPerMinute = caloriesPerMinute;
    }


    public String getName() {
        return name;
    }


    public int getDurationMinutes() {
        return durationMinutes;
    }


    public int getCaloriesPerMinute() {
        return caloriesPerMinute;
    }


    public int caloriesBurned() {
        return durationMinutes * caloriesPerMinute;
    }


    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }


    @Override
    public String toString() {
        return String.format("Exercise{name='%s', duration=%dmin, cal/min=%d}",
                name, durationMinutes, caloriesPerMinute);
    }
}