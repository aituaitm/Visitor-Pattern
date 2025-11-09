package com.fitness.tracker.visitor;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class WorkoutRoutine implements Element {
    private final String title;
    private final List<Exercise> exercises = new ArrayList<>();


    public WorkoutRoutine(String title) {
        this.title = Objects.requireNonNull(title);
    }


    public String getTitle() {
        return title;
    }


    public void addExercise(Exercise ex) {
        exercises.add(Objects.requireNonNull(ex));
    }


    public List<Exercise> getExercises() {
        return Collections.unmodifiableList(exercises);
    }


    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }


    @Override
    public String toString() {
        return String.format("WorkoutRoutine{title='%s', exercises=%d}", title, exercises.size());
    }
}