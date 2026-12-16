package leetcode.binary_search.lc_2540_minimum_common_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2540_MinimumCommonValue_Approach2}.
 * Problem: Minimum Common Value - https://leetcode.com/problems/minimum-common-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2540_MinimumCommonValue_Approach2Test {

    private final Solution2540_MinimumCommonValue_Approach2 solution = new Solution2540_MinimumCommonValue_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3], nums2 = [2,4]
        // Output: 2
        int[] nums1 = new int[]{1, 2, 3};
        int[] nums2 = new int[]{2, 4};
        int expected = 2;

        int actual = solution.getCommon(nums1, nums2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2,3,6], nums2 = [2,3,4,5]
        // Output: 2
        int[] nums1 = new int[]{1, 2, 3, 6};
        int[] nums2 = new int[]{2, 3, 4, 5};
        int expected = 2;

        int actual = solution.getCommon(nums1, nums2);

        assertEquals(expected, actual);
    }
}
