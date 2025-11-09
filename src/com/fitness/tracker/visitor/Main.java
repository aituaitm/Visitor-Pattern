package com.fitness.tracker.visitor;


public class Main {
    public static void main(String[] args) {
        User user = new User("akbota");


        WorkoutRoutine morning = new WorkoutRoutine("Morning Express");
        morning.addExercise(new Exercise("Jumping Jacks", 10, 8));
        morning.addExercise(new Exercise("Push-ups", 5, 10));


        WorkoutRoutine evening = new WorkoutRoutine("Evening Strength");
        evening.addExercise(new Exercise("Squats", 12, 9));
        evening.addExercise(new Exercise("Plank", 4, 6));


        user.addRoutine(morning);
        user.addRoutine(evening);


        ReportVisitor reportVisitor = new ReportVisitor();
        user.accept(reportVisitor);
        System.out.println("--- REPORT ---");
        System.out.println(reportVisitor.getReport());


        CaloriesVisitor caloriesVisitor = new CaloriesVisitor();
        user.accept(caloriesVisitor);
        System.out.println("Total calories burned (all routines): " + caloriesVisitor.getTotalCalories());


        CaloriesVisitor perRoutineVisitor = new CaloriesVisitor();
        morning.accept(perRoutineVisitor);
        System.out.println("Morning routine calories: " + perRoutineVisitor.getLastRoutineCalories());

  }
}