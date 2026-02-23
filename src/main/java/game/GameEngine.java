package game;

import exercise.Exercise;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class GameEngine {

    private List<Exercise> exercises = new ArrayList<>();
    private int index = 0;

    private int score = 0;
    private int level = 1;
    private int combo = 0;
    private double calories = 0;

    //  constructor ไม่มี parameter
    public GameEngine() {
        exercises.add(new Exercise("Jumping Jacks", "jumpingjacks.gif", 5));
        exercises.add(new Exercise("Push Ups", "pushups.gif", 5));
        exercises.add(new Exercise("Squats", "squats.gif", 5));
        exercises.add(new Exercise("Plank", "plank.gif", 5));
        exercises.add(new Exercise("High Knees", "HighKnees.gif", 5));
        //exercises.add(new Exercise("MountainClimber", "MountainClimber.gif", 5));
        //exercises.add(new Exercise("SitUp", "SitUp.gif", 5));
        // สุ่มลำดับท่า → ลดปัญหาภาพซ้ำ
        //Collections.shuffle(exercises);
    }

    // คืน Exercise object ปัจจุบัน
    public Exercise getCurrentExerciseObj() {
        return exercises.get(index);
    }

    public String getCurrentExercise() {
        return exercises.get(index).getName();
    }

    public int getTimeLimit() {
        return exercises.get(index).getDuration();
    }

    public void doExercise(int time) {
        score += 10;
        combo++;
        calories += time * 0.15;

        if (score % 50 == 0) level++;

        index++;   // ให้ index วิ่งจนเกิน size ได้
    }

    //  ใช้เช็คจบเกม → success
    public boolean isFinished() {
        return index >= exercises.size();
    }

    // ================= getters =================

    public int getScore() {
        return score;
    }

    public int getLevel() {
        return level;
    }

    public int getCombo() {
        return combo;
    }

    public double getCalories() {
        return calories;
    }
}