package leetcode.strings.lc_2224_minimum_number_of_operations_to_convert_time.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2224_MinimumNumberOfOperationsToConvertTime}.
 * Problem: Minimum Number of Operations to Convert Time - https://leetcode.com/problems/minimum-number-of-operations-to-convert-time/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2224_MinimumNumberOfOperationsToConvertTimeTest {

    private final Solution2224_MinimumNumberOfOperationsToConvertTime solution = new Solution2224_MinimumNumberOfOperationsToConvertTime();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  current = "02:30", correct = "04:35"
        // Output: 3
        String current = "02:30";
        String correct = "04:35";
        int expected = 3;

        int actual = solution.convertTime(current, correct);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  current = "11:00", correct = "11:01"
        // Output: 1
        String current = "11:00";
        String correct = "11:01";
        int expected = 1;

        int actual = solution.convertTime(current, correct);

        assertEquals(expected, actual);
    }
}
