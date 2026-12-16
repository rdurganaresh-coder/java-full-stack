package leetcode.dp.lc_2380_time_needed_to_rearrange_a_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2380_TimeNeededToRearrangeABinaryString}.
 * Problem: Time Needed to Rearrange a Binary String - https://leetcode.com/problems/time-needed-to-rearrange-a-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2380_TimeNeededToRearrangeABinaryStringTest {

    private final Solution2380_TimeNeededToRearrangeABinaryString solution = new Solution2380_TimeNeededToRearrangeABinaryString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "0110101"
        // Output: 4
        String s = "0110101";
        int expected = 4;

        int actual = solution.secondsToRemoveOccurrences(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "11100"
        // Output: 0
        String s = "11100";
        int expected = 0;

        int actual = solution.secondsToRemoveOccurrences(s);

        assertEquals(expected, actual);
    }
}
