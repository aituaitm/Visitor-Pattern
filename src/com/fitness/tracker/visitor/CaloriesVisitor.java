package com.fitness.tracker.visitor;


public class CaloriesVisitor implements Visitor {
    private int totalCalories = 0;
    private int lastRoutineCalories = 0;


    public int getTotalCalories() {
        return totalCalories;
    }


    public int getLastRoutineCalories() {
        return lastRoutineCalories;
    }


    @Override
    public void visit(Exercise exercise) {
        int c = exercise.caloriesBurned();
        totalCalories += c;
        lastRoutineCalories += c;
    }


    @Override
    public void visit(WorkoutRoutine routine) {
        lastRoutineCalories = 0;
        for (Exercise e : routine.getExercises()) {
            e.accept(this);
        }
    }


    @Override
    public void visit(User user) {
        for (WorkoutRoutine r : user.getRoutines()) {
            r.accept(this);
        }
    }
}