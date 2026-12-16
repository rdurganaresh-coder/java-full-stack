package leetcode.strings.lc_2243_calculate_digit_sum_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2243_CalculateDigitSumOfAString_Approach1}.
 * Problem: Calculate Digit Sum of a String - https://leetcode.com/problems/calculate-digit-sum-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2243_CalculateDigitSumOfAString_Approach1Test {

    private final Solution2243_CalculateDigitSumOfAString_Approach1 solution = new Solution2243_CalculateDigitSumOfAString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "11111222223", k = 3
        // Output: "135"
        String s = "11111222223";
        int k = 3;
        String expected = "135";

        String actual = solution.digitSum(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "00000000", k = 3
        // Output: "000"
        String s = "00000000";
        int k = 3;
        String expected = "000";

        String actual = solution.digitSum(s, k);

        assertEquals(expected, actual);
    }
}
