package leetcode.strings.lc_2437_number_of_valid_clock_times.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2437_NumberOfValidClockTimes}.
 * Problem: Number of Valid Clock Times - https://leetcode.com/problems/number-of-valid-clock-times/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2437_NumberOfValidClockTimesTest {

    private final Solution2437_NumberOfValidClockTimes solution = new Solution2437_NumberOfValidClockTimes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  time = "?5:00"
        // Output: 2
        String time = "?5:00";
        int expected = 2;

        int actual = solution.countTime(time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  time = "0?:0?"
        // Output: 100
        String time = "0?:0?";
        int expected = 100;

        int actual = solution.countTime(time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  time = "??:??"
        // Output: 1440
        String time = "??:??";
        int expected = 1440;

        int actual = solution.countTime(time);

        assertEquals(expected, actual);
    }
}
