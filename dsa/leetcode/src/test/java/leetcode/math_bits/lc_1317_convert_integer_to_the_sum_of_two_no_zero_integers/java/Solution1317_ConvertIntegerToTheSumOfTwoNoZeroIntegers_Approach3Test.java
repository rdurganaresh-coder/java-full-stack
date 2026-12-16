package leetcode.math_bits.lc_1317_convert_integer_to_the_sum_of_two_no_zero_integers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3}.
 * Problem: Convert Integer to the Sum of Two No-Zero Integers - https://leetcode.com/problems/convert-integer-to-the-sum-of-two-no-zero-integers/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3Test {

    private final Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3 solution = new Solution1317_ConvertIntegerToTheSumOfTwoNoZeroIntegers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 2
        // Output: [1,1]
        int n = 2;
        int[] expected = new int[]{1, 1};

        int[] actual = solution.getNoZeroIntegers(n);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 11
        // Output: [2,9]
        int n = 11;
        int[] expected = new int[]{2, 9};

        int[] actual = solution.getNoZeroIntegers(n);

        assertArrayEquals(expected, actual);
    }
}
