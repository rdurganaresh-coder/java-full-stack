package leetcode.dp.lc_3579_minimum_steps_to_convert_string_with_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3579_MinimumStepsToConvertStringWithOperations_Approach2}.
 * Problem: Minimum Steps to Convert String with Operations - https://leetcode.com/problems/minimum-steps-to-convert-string-with-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3579_MinimumStepsToConvertStringWithOperations_Approach2Test {

    private final Solution3579_MinimumStepsToConvertStringWithOperations_Approach2 solution = new Solution3579_MinimumStepsToConvertStringWithOperations_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word1 = "abcdf", word2 = "dacbe"
        // Output: 4
        String word1 = "abcdf";
        String word2 = "dacbe";
        int expected = 4;

        int actual = solution.minOperations(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word1 = "abceded", word2 = "baecfef"
        // Output: 4
        String word1 = "abceded";
        String word2 = "baecfef";
        int expected = 4;

        int actual = solution.minOperations(word1, word2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word1 = "abcdef", word2 = "fedabc"
        // Output: 2
        String word1 = "abcdef";
        String word2 = "fedabc";
        int expected = 2;

        int actual = solution.minOperations(word1, word2);

        assertEquals(expected, actual);
    }
}
