package leetcode.binary_search.lc_2111_minimum_operations_to_make_the_array_k_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2111_MinimumOperationsToMakeTheArrayKIncreasing}.
 * Problem: Minimum Operations to Make the Array K-Increasing - https://leetcode.com/problems/minimum-operations-to-make-the-array-k-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2111_MinimumOperationsToMakeTheArrayKIncreasingTest {

    private final Solution2111_MinimumOperationsToMakeTheArrayKIncreasing solution = new Solution2111_MinimumOperationsToMakeTheArrayKIncreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [5,4,3,2,1], k = 1
        // Output: 4
        int[] arr = new int[]{5, 4, 3, 2, 1};
        int k = 1;
        int expected = 4;

        int actual = solution.kIncreasing(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,1,5,2,6,2], k = 2
        // Output: 0
        int[] arr = new int[]{4, 1, 5, 2, 6, 2};
        int k = 2;
        int expected = 0;

        int actual = solution.kIncreasing(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [4,1,5,2,6,2], k = 3
        // Output: 2
        int[] arr = new int[]{4, 1, 5, 2, 6, 2};
        int k = 3;
        int expected = 2;

        int actual = solution.kIncreasing(arr, k);

        assertEquals(expected, actual);
    }
}
