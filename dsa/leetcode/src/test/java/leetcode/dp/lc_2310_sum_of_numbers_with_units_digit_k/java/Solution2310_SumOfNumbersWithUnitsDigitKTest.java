package leetcode.dp.lc_2310_sum_of_numbers_with_units_digit_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2310_SumOfNumbersWithUnitsDigitK}.
 * Problem: Sum of Numbers With Units Digit K - https://leetcode.com/problems/sum-of-numbers-with-units-digit-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2310_SumOfNumbersWithUnitsDigitKTest {

    private final Solution2310_SumOfNumbersWithUnitsDigitK solution = new Solution2310_SumOfNumbersWithUnitsDigitK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 58, k = 9
        // Output: 2
        int num = 58;
        int k = 9;
        int expected = 2;

        int actual = solution.minimumNumbers(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 37, k = 2
        // Output: -1
        int num = 37;
        int k = 2;
        int expected = -1;

        int actual = solution.minimumNumbers(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = 0, k = 7
        // Output: 0
        int num = 0;
        int k = 7;
        int expected = 0;

        int actual = solution.minimumNumbers(num, k);

        assertEquals(expected, actual);
    }
}
