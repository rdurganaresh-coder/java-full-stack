package leetcode.heaps.lc_0786_k_th_smallest_prime_fraction.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0786_KThSmallestPrimeFraction_Approach2}.
 * Problem: K-th Smallest Prime Fraction - https://leetcode.com/problems/k-th-smallest-prime-fraction/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0786_KThSmallestPrimeFraction_Approach2Test {

    private final Solution0786_KThSmallestPrimeFraction_Approach2 solution = new Solution0786_KThSmallestPrimeFraction_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,5], k = 3
        // Output: [2,5]
        int[] arr = new int[]{1, 2, 3, 5};
        int k = 3;
        int[] expected = new int[]{2, 5};

        int[] actual = solution.kthSmallestPrimeFraction(arr, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,7], k = 1
        // Output: [1,7]
        int[] arr = new int[]{1, 7};
        int k = 1;
        int[] expected = new int[]{1, 7};

        int[] actual = solution.kthSmallestPrimeFraction(arr, k);

        assertArrayEquals(expected, actual);
    }
}
