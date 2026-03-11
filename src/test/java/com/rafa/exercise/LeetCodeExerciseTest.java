package com.rafa.exercise;

import static org.junit.Assert.assertEquals;
import org.junit.Test;

public class LeetCodeExerciseTest {

    @Test
    public void testSum() {
        assertEquals(5, LeetCodeExercise.sum(2, 3));
        assertEquals(-1, LeetCodeExercise.sum(2, -3));
    }
}
