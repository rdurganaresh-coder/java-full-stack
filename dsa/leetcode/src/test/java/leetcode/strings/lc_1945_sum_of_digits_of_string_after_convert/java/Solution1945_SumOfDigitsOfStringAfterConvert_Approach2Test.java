package leetcode.strings.lc_1945_sum_of_digits_of_string_after_convert.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1945_SumOfDigitsOfStringAfterConvert_Approach2}.
 * Problem: Sum of Digits of String After Convert - https://leetcode.com/problems/sum-of-digits-of-string-after-convert/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1945_SumOfDigitsOfStringAfterConvert_Approach2Test {

    private final Solution1945_SumOfDigitsOfStringAfterConvert_Approach2 solution = new Solution1945_SumOfDigitsOfStringAfterConvert_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "iiii", k = 1
        // Output: 36
        String s = "iiii";
        int k = 1;
        int expected = 36;

        int actual = solution.getLucky(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode", k = 2
        // Output: 6
        String s = "leetcode";
        int k = 2;
        int expected = 6;

        int actual = solution.getLucky(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zbax", k = 2
        // Output: 8
        String s = "zbax";
        int k = 2;
        int expected = 8;

        int actual = solution.getLucky(s, k);

        assertEquals(expected, actual);
    }
}
