package leetcode.stacks_queues.lc_0496_next_greater_element_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0496_NextGreaterElementI_Approach1}.
 * Problem: Next Greater Element I - https://leetcode.com/problems/next-greater-element-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0496_NextGreaterElementI_Approach1Test {

    private final Solution0496_NextGreaterElementI_Approach1 solution = new Solution0496_NextGreaterElementI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,1,2], nums2 = [1,3,4,2]
        // Output: [-1,3,-1]
        int[] nums1 = new int[]{4, 1, 2};
        int[] nums2 = new int[]{1, 3, 4, 2};
        int[] expected = new int[]{-1, 3, -1};

        int[] actual = solution.nextGreaterElement(nums1, nums2);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,4], nums2 = [1,2,3,4]
        // Output: [3,-1]
        int[] nums1 = new int[]{2, 4};
        int[] nums2 = new int[]{1, 2, 3, 4};
        int[] expected = new int[]{3, -1};

        int[] actual = solution.nextGreaterElement(nums1, nums2);

        assertArrayEquals(expected, actual);
    }
}
