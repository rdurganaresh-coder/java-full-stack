package leetcode.arrays.lc_2895_minimum_processing_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2895_MinimumProcessingTime}.
 * Problem: Minimum Processing Time - https://leetcode.com/problems/minimum-processing-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2895_MinimumProcessingTimeTest {

    private final Solution2895_MinimumProcessingTime solution = new Solution2895_MinimumProcessingTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  processorTime = [8,10], tasks = [2,2,3,1,8,7,4,5]
        // Output: 16
        List<Integer> processorTime = new ArrayList<>(List.of(8, 10));
        List<Integer> tasks = new ArrayList<>(List.of(2, 2, 3, 1, 8, 7, 4, 5));
        int expected = 16;

        int actual = solution.minProcessingTime(processorTime, tasks);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  processorTime = [10,20], tasks = [2,3,1,2,5,8,4,3]
        // Output: 23
        List<Integer> processorTime = new ArrayList<>(List.of(10, 20));
        List<Integer> tasks = new ArrayList<>(List.of(2, 3, 1, 2, 5, 8, 4, 3));
        int expected = 23;

        int actual = solution.minProcessingTime(processorTime, tasks);

        assertEquals(expected, actual);
    }
}
