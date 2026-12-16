package leetcode.stacks_queues.lc_0739_daily_temperatures.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0739_DailyTemperatures}.
 * Problem: Daily Temperatures - https://leetcode.com/problems/daily-temperatures/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0739_DailyTemperaturesTest {

    private final Solution0739_DailyTemperatures solution = new Solution0739_DailyTemperatures();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  temperatures = [73,74,75,71,69,72,76,73]
        // Output: [1,1,4,2,1,1,0,0]
        int[] temperatures = new int[]{73, 74, 75, 71, 69, 72, 76, 73};
        int[] expected = new int[]{1, 1, 4, 2, 1, 1, 0, 0};

        int[] actual = solution.dailyTemperatures(temperatures);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  temperatures = [30,40,50,60]
        // Output: [1,1,1,0]
        int[] temperatures = new int[]{30, 40, 50, 60};
        int[] expected = new int[]{1, 1, 1, 0};

        int[] actual = solution.dailyTemperatures(temperatures);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  temperatures = [30,60,90]
        // Output: [1,1,0]
        int[] temperatures = new int[]{30, 60, 90};
        int[] expected = new int[]{1, 1, 0};

        int[] actual = solution.dailyTemperatures(temperatures);

        assertArrayEquals(expected, actual);
    }
}
