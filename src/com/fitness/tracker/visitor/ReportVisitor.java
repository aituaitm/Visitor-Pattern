package com.fitness.tracker.visitor;


public class ReportVisitor implements Visitor {
    private final StringBuilder sb = new StringBuilder();
    private int routineCounter = 0;


    public String getReport() {
        return sb.toString();
    }


    @Override
    public void visit(Exercise exercise) {
        sb.append(String.format(" - %s: %d min, %d cal/min, %d cal\n",
                exercise.getName(), exercise.getDurationMinutes(),
                exercise.getCaloriesPerMinute(), exercise.caloriesBurned()));
    }


    @Override
    public void visit(WorkoutRoutine routine) {
        routineCounter++;
        sb.append(String.format("Routine %d: %s\n", routineCounter, routine.getTitle()));
        if (routine.getExercises().isEmpty()) {
            sb.append(" (no exercises)\n");
            return;
        }
        for (Exercise e : routine.getExercises()) {
            e.accept(this);
        }
    }


    @Override
    public void visit(User user) {
        sb.append(String.format("User: %s\n", user.getUsername()));
        if (user.getRoutines().isEmpty()) {
            sb.append(" (no routines)\n");
            return;
        }
        for (WorkoutRoutine r : user.getRoutines()) {
            r.accept(this);
        }
    }
}