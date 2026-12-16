package leetcode.dp.lc_0902_numbers_at_most_n_given_digit_set.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0902_NumbersAtMostNGivenDigitSet_Approach1}.
 * Problem: Numbers At Most N Given Digit Set - https://leetcode.com/problems/numbers-at-most-n-given-digit-set/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0902_NumbersAtMostNGivenDigitSet_Approach1Test {

    private final Solution0902_NumbersAtMostNGivenDigitSet_Approach1 solution = new Solution0902_NumbersAtMostNGivenDigitSet_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  digits = ["1","3","5","7"], n = 100
        // Output: 20
        String[] D = new String[]{"1", "3", "5", "7"};
        int N = 100;
        int expected = 20;

        int actual = solution.atMostNGivenDigitSet(D, N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  digits = ["1","4","9"], n = 1000000000
        // Output: 29523
        String[] D = new String[]{"1", "4", "9"};
        int N = 1000000000;
        int expected = 29523;

        int actual = solution.atMostNGivenDigitSet(D, N);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  digits = ["7"], n = 8
        // Output: 1
        String[] D = new String[]{"7"};
        int N = 8;
        int expected = 1;

        int actual = solution.atMostNGivenDigitSet(D, N);

        assertEquals(expected, actual);
    }
}
