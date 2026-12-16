package leetcode.math_bits.lc_1281_subtract_the_product_and_sum_of_digits_of_an_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2}.
 * Problem: Subtract the Product and Sum of Digits of an Integer - https://leetcode.com/problems/subtract-the-product-and-sum-of-digits-of-an-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2Test {

    private final Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2 solution = new Solution1281_SubtractTheProductAndSumOfDigitsOfAnInteger_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 234
        // Output: 15
        int n = 234;
        int expected = 15;

        int actual = solution.subtractProductAndSum(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4421
        // Output: 21
        int n = 4421;
        int expected = 21;

        int actual = solution.subtractProductAndSum(n);

        assertEquals(expected, actual);
    }
}
