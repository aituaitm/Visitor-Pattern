package com.fitness.tracker.visitor;


import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;


public class User implements Element {
    private final String username;
    private final List<WorkoutRoutine> routines = new ArrayList<>();


    public User(String username) {
        this.username = Objects.requireNonNull(username);
    }


    public String getUsername() {
        return username;
    }


    public void addRoutine(WorkoutRoutine routine) {
        routines.add(Objects.requireNonNull(routine));
    }


    public List<WorkoutRoutine> getRoutines() {
        return Collections.unmodifiableList(routines);
    }


    @Override
    public void accept(Visitor visitor) {
        visitor.visit(this);
    }


    @Override
    public String toString() {
        return String.format("User{username='%s', routines=%d}", username, routines.size());
    }
}