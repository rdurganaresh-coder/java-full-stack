package leetcode.math_bits.lc_1903_largest_odd_number_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1903_LargestOddNumberInString_Approach1}.
 * Problem: Largest Odd Number in String - https://leetcode.com/problems/largest-odd-number-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1903_LargestOddNumberInString_Approach1Test {

    private final Solution1903_LargestOddNumberInString_Approach1 solution = new Solution1903_LargestOddNumberInString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "52"
        // Output: "5"
        String num = "52";
        String expected = "5";

        String actual = solution.largestOddNumber(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "4206"
        // Output: ""
        String num = "4206";
        String expected = "";

        String actual = solution.largestOddNumber(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "35427"
        // Output: "35427"
        String num = "35427";
        String expected = "35427";

        String actual = solution.largestOddNumber(num);

        assertEquals(expected, actual);
    }
}
