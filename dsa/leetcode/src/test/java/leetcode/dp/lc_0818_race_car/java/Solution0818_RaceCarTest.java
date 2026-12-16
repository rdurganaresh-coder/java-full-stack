package leetcode.dp.lc_0818_race_car.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0818_RaceCar}.
 * Problem: Race Car - https://leetcode.com/problems/race-car/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0818_RaceCarTest {

    private final Solution0818_RaceCar solution = new Solution0818_RaceCar();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = 3
        // Output: 2
        int target = 3;
        int expected = 2;

        int actual = solution.racecar(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = 6
        // Output: 5
        int target = 6;
        int expected = 5;

        int actual = solution.racecar(target);

        assertEquals(expected, actual);
    }
}
