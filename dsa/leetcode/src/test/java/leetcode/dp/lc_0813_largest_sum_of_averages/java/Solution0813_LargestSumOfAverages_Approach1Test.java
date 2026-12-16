package leetcode.dp.lc_0813_largest_sum_of_averages.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0813_LargestSumOfAverages_Approach1}.
 * Problem: Largest Sum of Averages - https://leetcode.com/problems/largest-sum-of-averages/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0813_LargestSumOfAverages_Approach1Test {

    private final Solution0813_LargestSumOfAverages_Approach1 solution = new Solution0813_LargestSumOfAverages_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [9,1,2,3,9], k = 3
        // Output: 20.00000
        int[] A = new int[]{9, 1, 2, 3, 9};
        int K = 3;
        double expected = 20.0;

        double actual = solution.largestSumOfAverages(A, K);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5,6,7], k = 4
        // Output: 20.50000
        int[] A = new int[]{1, 2, 3, 4, 5, 6, 7};
        int K = 4;
        double expected = 20.5;

        double actual = solution.largestSumOfAverages(A, K);

        assertEquals(expected, actual, 1e-5);
    }
}
