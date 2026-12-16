package leetcode.dp.lc_1987_number_of_unique_good_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1987_NumberOfUniqueGoodSubsequences_Approach2}.
 * Problem: Number of Unique Good Subsequences - https://leetcode.com/problems/number-of-unique-good-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1987_NumberOfUniqueGoodSubsequences_Approach2Test {

    private final Solution1987_NumberOfUniqueGoodSubsequences_Approach2 solution = new Solution1987_NumberOfUniqueGoodSubsequences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  binary = "001"
        // Output: 2
        String input = "001";
        int expected = 2;

        int actual = solution.numberOfUniqueGoodSubsequences(input);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  binary = "11"
        // Output: 2
        String input = "11";
        int expected = 2;

        int actual = solution.numberOfUniqueGoodSubsequences(input);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  binary = "101"
        // Output: 5
        String input = "101";
        int expected = 5;

        int actual = solution.numberOfUniqueGoodSubsequences(input);

        assertEquals(expected, actual);
    }
}
