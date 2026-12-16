package leetcode.math_bits.lc_2520_count_the_digits_that_divide_a_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2520_CountTheDigitsThatDivideANumber_Approach1}.
 * Problem: Count the Digits That Divide a Number - https://leetcode.com/problems/count-the-digits-that-divide-a-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2520_CountTheDigitsThatDivideANumber_Approach1Test {

    private final Solution2520_CountTheDigitsThatDivideANumber_Approach1 solution = new Solution2520_CountTheDigitsThatDivideANumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 7
        // Output: 1
        int num = 7;
        int expected = 1;

        int actual = solution.countDigits(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 121
        // Output: 2
        int num = 121;
        int expected = 2;

        int actual = solution.countDigits(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 1248
        // Output: 4
        int num = 1248;
        int expected = 4;

        int actual = solution.countDigits(num);

        assertEquals(expected, actual);
    }
}
