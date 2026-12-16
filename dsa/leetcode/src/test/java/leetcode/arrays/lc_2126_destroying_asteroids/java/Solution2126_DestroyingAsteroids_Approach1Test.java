package leetcode.arrays.lc_2126_destroying_asteroids.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2126_DestroyingAsteroids_Approach1}.
 * Problem: Destroying Asteroids - https://leetcode.com/problems/destroying-asteroids/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2126_DestroyingAsteroids_Approach1Test {

    private final Solution2126_DestroyingAsteroids_Approach1 solution = new Solution2126_DestroyingAsteroids_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  mass = 10, asteroids = [3,9,19,5,21]
        // Output: true
        int mass = 10;
        int[] asteroids = new int[]{3, 9, 19, 5, 21};
        boolean expected = true;

        boolean actual = solution.asteroidsDestroyed(mass, asteroids);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  mass = 5, asteroids = [4,9,23,4]
        // Output: false
        int mass = 5;
        int[] asteroids = new int[]{4, 9, 23, 4};
        boolean expected = false;

        boolean actual = solution.asteroidsDestroyed(mass, asteroids);

        assertEquals(expected, actual);
    }
}
