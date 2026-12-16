package leetcode.math_bits.lc_1837_sum_of_digits_in_base_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1837_SumOfDigitsInBaseK_Approach1}.
 * Problem: Sum of Digits in Base K - https://leetcode.com/problems/sum-of-digits-in-base-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1837_SumOfDigitsInBaseK_Approach1Test {

    private final Solution1837_SumOfDigitsInBaseK_Approach1 solution = new Solution1837_SumOfDigitsInBaseK_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 34, k = 6
        // Output: 9
        int n = 34;
        int k = 6;
        int expected = 9;

        int actual = solution.sumBase(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10, k = 10
        // Output: 1
        int n = 10;
        int k = 10;
        int expected = 1;

        int actual = solution.sumBase(n, k);

        assertEquals(expected, actual);
    }
}
