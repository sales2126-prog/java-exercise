package com.rafa;

import com.rafa.exercise.LeetCodeExercise;

/**
 * Hello world!
 *
 */
public class App {
    private final LeetCodeExercise exercise;

    public App(LeetCodeExercise exercise) {
        this.exercise = exercise;
    }

    public static void main(String[] args) {

        System.out.println("Test Sum:");
        System.out.println(LeetCodeExercise.sum(2,3));

        System.out.println("Test Even:");
        System.out.println(LeetCodeExercise.isEven(4));

        System.out.println("Test Reverse:");
        System.out.println(LeetCodeExercise.reverse("hello"));

        System.out.println("Test Max:");
        System.out.println(LeetCodeExercise.max(new int[]{1,5,3}));

    }
}
