package leetcode.arrays.lc_3483_unique_3_digit_even_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3483_Unique3DigitEvenNumbers_Approach2}.
 * Problem: Unique 3-Digit Even Numbers - https://leetcode.com/problems/unique-3-digit-even-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3483_Unique3DigitEvenNumbers_Approach2Test {

    private final Solution3483_Unique3DigitEvenNumbers_Approach2 solution = new Solution3483_Unique3DigitEvenNumbers_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  digits = [1,2,3,4]
        // Output: 12
        int[] digits = new int[]{1, 2, 3, 4};
        int expected = 12;

        int actual = solution.totalNumbers(digits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  digits = [0,2,2]
        // Output: 2
        int[] digits = new int[]{0, 2, 2};
        int expected = 2;

        int actual = solution.totalNumbers(digits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  digits = [6,6,6]
        // Output: 1
        int[] digits = new int[]{6, 6, 6};
        int expected = 1;

        int actual = solution.totalNumbers(digits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  digits = [1,3,5]
        // Output: 0
        int[] digits = new int[]{1, 3, 5};
        int expected = 0;

        int actual = solution.totalNumbers(digits);

        assertEquals(expected, actual);
    }
}
