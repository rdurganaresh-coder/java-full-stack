package leetcode.dp.lc_3448_count_substrings_divisible_by_last_digit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3448_CountSubstringsDivisibleByLastDigit_Approach3}.
 * Problem: Count Substrings Divisible By Last Digit - https://leetcode.com/problems/count-substrings-divisible-by-last-digit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3448_CountSubstringsDivisibleByLastDigit_Approach3Test {

    private final Solution3448_CountSubstringsDivisibleByLastDigit_Approach3 solution = new Solution3448_CountSubstringsDivisibleByLastDigit_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "12936"
        // Output: 11
        String s = "12936";
        long expected = 11L;

        long actual = solution.countSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "5701283"
        // Output: 18
        String s = "5701283";
        long expected = 18L;

        long actual = solution.countSubstrings(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1010101010"
        // Output: 25
        String s = "1010101010";
        long expected = 25L;

        long actual = solution.countSubstrings(s);

        assertEquals(expected, actual);
    }
}
