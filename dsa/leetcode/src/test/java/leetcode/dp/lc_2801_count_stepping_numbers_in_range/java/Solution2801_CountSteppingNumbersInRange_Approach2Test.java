package leetcode.dp.lc_2801_count_stepping_numbers_in_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2801_CountSteppingNumbersInRange_Approach2}.
 * Problem: Count Stepping Numbers in Range - https://leetcode.com/problems/count-stepping-numbers-in-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2801_CountSteppingNumbersInRange_Approach2Test {

    private final Solution2801_CountSteppingNumbersInRange_Approach2 solution = new Solution2801_CountSteppingNumbersInRange_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = "1", high = "11"
        // Output: 10
        String low = "1";
        String high = "11";
        int expected = 10;

        int actual = solution.countSteppingNumbers(low, high);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = "90", high = "101"
        // Output: 2
        String low = "90";
        String high = "101";
        int expected = 2;

        int actual = solution.countSteppingNumbers(low, high);

        assertEquals(expected, actual);
    }
}
