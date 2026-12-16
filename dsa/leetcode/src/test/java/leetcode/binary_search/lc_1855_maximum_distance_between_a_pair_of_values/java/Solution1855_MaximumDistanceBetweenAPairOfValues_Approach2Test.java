package leetcode.binary_search.lc_1855_maximum_distance_between_a_pair_of_values.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2}.
 * Problem: Maximum Distance Between a Pair of Values - https://leetcode.com/problems/maximum-distance-between-a-pair-of-values/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2Test {

    private final Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2 solution = new Solution1855_MaximumDistanceBetweenAPairOfValues_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [55,30,5,4,2], nums2 = [100,20,10,10,5]
        // Output: 2
        int[] nums1 = new int[]{55, 30, 5, 4, 2};
        int[] nums2 = new int[]{100, 20, 10, 10, 5};
        int expected = 2;

        int actual = solution.maxDistance(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,2,2], nums2 = [10,10,1]
        // Output: 1
        int[] nums1 = new int[]{2, 2, 2};
        int[] nums2 = new int[]{10, 10, 1};
        int expected = 1;

        int actual = solution.maxDistance(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [30,29,19,5], nums2 = [25,25,25,25,25]
        // Output: 2
        int[] nums1 = new int[]{30, 29, 19, 5};
        int[] nums2 = new int[]{25, 25, 25, 25, 25};
        int expected = 2;

        int actual = solution.maxDistance(nums1, nums2);

        assertEquals(expected, actual);
    }
}
