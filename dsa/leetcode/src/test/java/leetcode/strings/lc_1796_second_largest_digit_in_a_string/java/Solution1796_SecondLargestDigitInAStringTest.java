package leetcode.strings.lc_1796_second_largest_digit_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1796_SecondLargestDigitInAString}.
 * Problem: Second Largest Digit in a String - https://leetcode.com/problems/second-largest-digit-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1796_SecondLargestDigitInAStringTest {

    private final Solution1796_SecondLargestDigitInAString solution = new Solution1796_SecondLargestDigitInAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "dfa12321afd"
        // Output: 2
        String s = "dfa12321afd";
        int expected = 2;

        int actual = solution.secondHighest(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abc1111"
        // Output: -1
        String s = "abc1111";
        int expected = -1;

        int actual = solution.secondHighest(s);

        assertEquals(expected, actual);
    }
}
