package leetcode.dp.lc_1191_k_concatenation_maximum_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1191_KConcatenationMaximumSum}.
 * Problem: K-Concatenation Maximum Sum - https://leetcode.com/problems/k-concatenation-maximum-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1191_KConcatenationMaximumSumTest {

    private final Solution1191_KConcatenationMaximumSum solution = new Solution1191_KConcatenationMaximumSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1, 2], k = 3
        // Output: 9
        int[] arr = new int[]{1, 2};
        int k = 3;
        int expected = 9;

        int actual = solution.kConcatenationMaxSum(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1, -2, 1], k = 5
        // Output: 2
        int[] arr = new int[]{1, -2, 1};
        int k = 5;
        int expected = 2;

        int actual = solution.kConcatenationMaxSum(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [-1, -2], k = 7
        // Output: 0
        int[] arr = new int[]{-1, -2};
        int k = 7;
        int expected = 0;

        int actual = solution.kConcatenationMaxSum(arr, k);

        assertEquals(expected, actual);
    }
}
