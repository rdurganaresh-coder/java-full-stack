package leetcode.arrays.lc_0454_4sum_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0454_Problem4sumIi}.
 * Problem: 4Sum II - https://leetcode.com/problems/4sum-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0454_Problem4sumIiTest {

    private final Solution0454_Problem4sumIi solution = new Solution0454_Problem4sumIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2], nums2 = [-2,-1], nums3 = [-1,2], nums4 = [0,2]
        // Output: 2
        int[] nums1 = new int[]{1, 2};
        int[] nums2 = new int[]{-2, -1};
        int[] nums3 = new int[]{-1, 2};
        int[] nums4 = new int[]{0, 2};
        int expected = 2;

        int actual = solution.fourSumCount(nums1, nums2, nums3, nums4);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [0], nums2 = [0], nums3 = [0], nums4 = [0]
        // Output: 1
        int[] nums1 = new int[]{0};
        int[] nums2 = new int[]{0};
        int[] nums3 = new int[]{0};
        int[] nums4 = new int[]{0};
        int expected = 1;

        int actual = solution.fourSumCount(nums1, nums2, nums3, nums4);

        assertEquals(expected, actual);
    }
}
