package leetcode.math_bits.lc_1523_count_odd_numbers_in_an_interval_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1523_CountOddNumbersInAnIntervalRange_Approach3}.
 * Problem: Count Odd Numbers in an Interval Range - https://leetcode.com/problems/count-odd-numbers-in-an-interval-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1523_CountOddNumbersInAnIntervalRange_Approach3Test {

    private final Solution1523_CountOddNumbersInAnIntervalRange_Approach3 solution = new Solution1523_CountOddNumbersInAnIntervalRange_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  low = 3, high = 7
        // Output: 3
        int low = 3;
        int high = 7;
        int expected = 3;

        int actual = solution.countOdds(low, high);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  low = 8, high = 10
        // Output: 1
        int low = 8;
        int high = 10;
        int expected = 1;

        int actual = solution.countOdds(low, high);

        assertEquals(expected, actual);
    }
}
