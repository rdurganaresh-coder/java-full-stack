package leetcode.stacks_queues.lc_0735_asteroid_collision.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0735_AsteroidCollision_Approach2}.
 * Problem: Asteroid Collision - https://leetcode.com/problems/asteroid-collision/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0735_AsteroidCollision_Approach2Test {

    private final Solution0735_AsteroidCollision_Approach2 solution = new Solution0735_AsteroidCollision_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  asteroids = [5,10,-5]
        // Output: [5,10]
        int[] asteroids = new int[]{5, 10, -5};
        int[] expected = new int[]{5, 10};

        int[] actual = solution.asteroidCollision(asteroids);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  asteroids = [8,-8]
        // Output: []
        int[] asteroids = new int[]{8, -8};
        int[] expected = new int[]{};

        int[] actual = solution.asteroidCollision(asteroids);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  asteroids = [10,2,-5]
        // Output: [10]
        int[] asteroids = new int[]{10, 2, -5};
        int[] expected = new int[]{10};

        int[] actual = solution.asteroidCollision(asteroids);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  asteroids = [3,5,-6,2,-1,4]
        // Output: [-6,2,4]
        int[] asteroids = new int[]{3, 5, -6, 2, -1, 4};
        int[] expected = new int[]{-6, 2, 4};

        int[] actual = solution.asteroidCollision(asteroids);

        assertArrayEquals(expected, actual);
    }
}
