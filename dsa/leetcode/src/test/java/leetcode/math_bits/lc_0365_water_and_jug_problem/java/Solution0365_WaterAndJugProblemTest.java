package leetcode.math_bits.lc_0365_water_and_jug_problem.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0365_WaterAndJugProblem}.
 * Problem: Water and Jug Problem - https://leetcode.com/problems/water-and-jug-problem/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0365_WaterAndJugProblemTest {

    private final Solution0365_WaterAndJugProblem solution = new Solution0365_WaterAndJugProblem();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  x = 3, y = 5, target = 4
        // Output: true
        int x = 3;
        int y = 5;
        int target = 4;
        boolean expected = true;

        boolean actual = solution.canMeasureWater(x, y, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  x = 2, y = 6, target = 5
        // Output: false
        int x = 2;
        int y = 6;
        int target = 5;
        boolean expected = false;

        boolean actual = solution.canMeasureWater(x, y, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  x = 1, y = 2, target = 3
        // Output: true
        int x = 1;
        int y = 2;
        int target = 3;
        boolean expected = true;

        boolean actual = solution.canMeasureWater(x, y, target);

        assertEquals(expected, actual);
    }
}
