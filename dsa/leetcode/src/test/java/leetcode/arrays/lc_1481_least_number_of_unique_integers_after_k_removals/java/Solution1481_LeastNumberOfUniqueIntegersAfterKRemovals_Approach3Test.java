package leetcode.arrays.lc_1481_least_number_of_unique_integers_after_k_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3}.
 * Problem: Least Number of Unique Integers after K Removals - https://leetcode.com/problems/least-number-of-unique-integers-after-k-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3Test {

    private final Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3 solution = new Solution1481_LeastNumberOfUniqueIntegersAfterKRemovals_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [5,5,4], k = 1
        // Output: 1
        int[] arr = new int[]{5, 5, 4};
        int k = 1;
        int expected = 1;

        int actual = solution.findLeastNumOfUniqueInts(arr, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [4,3,1,1,3,3,2], k = 3
        // Output: 2
        int[] arr = new int[]{4, 3, 1, 1, 3, 3, 2};
        int k = 3;
        int expected = 2;

        int actual = solution.findLeastNumOfUniqueInts(arr, k);

        assertEquals(expected, actual);
    }
}
