package leetcode.arrays.lc_2956_find_common_elements_between_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2956_FindCommonElementsBetweenTwoArrays_Approach1}.
 * Problem: Find Common Elements Between Two Arrays - https://leetcode.com/problems/find-common-elements-between-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2956_FindCommonElementsBetweenTwoArrays_Approach1Test {

    private final Solution2956_FindCommonElementsBetweenTwoArrays_Approach1 solution = new Solution2956_FindCommonElementsBetweenTwoArrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [2,3,2], nums2 = [1,2]
        // Output: [2,1]
        int[] nums1 = new int[]{2, 3, 2};
        int[] nums2 = new int[]{1, 2};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.findIntersectionValues(nums1, nums2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [4,3,2,3,1], nums2 = [2,2,5,2,3,6]
        // Output: [3,4]
        int[] nums1 = new int[]{4, 3, 2, 3, 1};
        int[] nums2 = new int[]{2, 2, 5, 2, 3, 6};
        int[] expected = new int[]{3, 4};

        int[] actual = solution.findIntersectionValues(nums1, nums2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums1 = [3,4,2,3], nums2 = [1,5]
        // Output: [0,0]
        int[] nums1 = new int[]{3, 4, 2, 3};
        int[] nums2 = new int[]{1, 5};
        int[] expected = new int[]{0, 0};

        int[] actual = solution.findIntersectionValues(nums1, nums2);

        assertArrayEquals(expected, actual);
    }
}
