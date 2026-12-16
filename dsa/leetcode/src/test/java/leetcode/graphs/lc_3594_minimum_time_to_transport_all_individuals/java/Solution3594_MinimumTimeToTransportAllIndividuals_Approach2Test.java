package leetcode.graphs.lc_3594_minimum_time_to_transport_all_individuals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3594_MinimumTimeToTransportAllIndividuals_Approach2}.
 * Problem: Minimum Time to Transport All Individuals - https://leetcode.com/problems/minimum-time-to-transport-all-individuals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3594_MinimumTimeToTransportAllIndividuals_Approach2Test {

    private final Solution3594_MinimumTimeToTransportAllIndividuals_Approach2 solution = new Solution3594_MinimumTimeToTransportAllIndividuals_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1, k = 1, m = 2, time = [5], mul = [1.0,1.3]
        // Output: 5.00000
        int n = 1;
        int k = 1;
        int m = 2;
        int[] time = new int[]{5};
        double[] mul = new double[]{1.0, 1.3};
        double expected = 5.0;

        double actual = solution.minTime(n, k, m, time, mul);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 2, m = 3, time = [2,5,8], mul = [1.0,1.5,0.75]
        // Output: 14.50000
        int n = 3;
        int k = 2;
        int m = 3;
        int[] time = new int[]{2, 5, 8};
        double[] mul = new double[]{1.0, 1.5, 0.75};
        double expected = 14.5;

        double actual = solution.minTime(n, k, m, time, mul);

        assertEquals(expected, actual, 1e-5);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2, k = 1, m = 2, time = [10,10], mul = [2.0,2.0]
        // Output: -1.00000
        int n = 2;
        int k = 1;
        int m = 2;
        int[] time = new int[]{10, 10};
        double[] mul = new double[]{2.0, 2.0};
        double expected = -1.0;

        double actual = solution.minTime(n, k, m, time, mul);

        assertEquals(expected, actual, 1e-5);
    }
}
