package leetcode.arrays.lc_3002_maximum_size_of_a_set_after_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3002_MaximumSizeOfASetAfterRemovals}.
 * Problem: Maximum Size of a Set After Removals - https://leetcode.com/problems/maximum-size-of-a-set-after-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3002_MaximumSizeOfASetAfterRemovalsTest {

    private final Solution3002_MaximumSizeOfASetAfterRemovals solution = new Solution3002_MaximumSizeOfASetAfterRemovals();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,1,2], nums2 = [1,1,1,1]
        // Output: 2
        int[] nums1 = new int[]{1, 2, 1, 2};
        int[] nums2 = new int[]{1, 1, 1, 1};
        int expected = 2;

        int actual = solution.maximumSetSize(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2,3,4,5,6], nums2 = [2,3,2,3,2,3]
        // Output: 5
        int[] nums1 = new int[]{1, 2, 3, 4, 5, 6};
        int[] nums2 = new int[]{2, 3, 2, 3, 2, 3};
        int expected = 5;

        int actual = solution.maximumSetSize(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [1,1,2,2,3,3], nums2 = [4,4,5,5,6,6]
        // Output: 6
        int[] nums1 = new int[]{1, 1, 2, 2, 3, 3};
        int[] nums2 = new int[]{4, 4, 5, 5, 6, 6};
        int expected = 6;

        int actual = solution.maximumSetSize(nums1, nums2);

        assertEquals(expected, actual);
    }
}
