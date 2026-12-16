package leetcode.dp.lc_1977_number_of_ways_to_separate_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1977_NumberOfWaysToSeparateNumbers_Approach1}.
 * Problem: Number of Ways to Separate Numbers - https://leetcode.com/problems/number-of-ways-to-separate-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1977_NumberOfWaysToSeparateNumbers_Approach1Test {

    private final Solution1977_NumberOfWaysToSeparateNumbers_Approach1 solution = new Solution1977_NumberOfWaysToSeparateNumbers_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "327"
        // Output: 2
        String num = "327";
        int expected = 2;

        int actual = solution.numberOfCombinations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "094"
        // Output: 0
        String num = "094";
        int expected = 0;

        int actual = solution.numberOfCombinations(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "0"
        // Output: 0
        String num = "0";
        int expected = 0;

        int actual = solution.numberOfCombinations(num);

        assertEquals(expected, actual);
    }
}
