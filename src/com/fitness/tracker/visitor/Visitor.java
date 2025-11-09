package com.fitness.tracker.visitor;


public interface Visitor {
    void visit(Exercise exercise);
    void visit(WorkoutRoutine routine);
    void visit(User user);
}