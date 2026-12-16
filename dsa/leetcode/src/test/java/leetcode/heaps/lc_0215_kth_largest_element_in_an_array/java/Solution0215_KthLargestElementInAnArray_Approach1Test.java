package leetcode.heaps.lc_0215_kth_largest_element_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0215_KthLargestElementInAnArray_Approach1}.
 * Problem: Kth Largest Element in an Array - https://leetcode.com/problems/kth-largest-element-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0215_KthLargestElementInAnArray_Approach1Test {

    private final Solution0215_KthLargestElementInAnArray_Approach1 solution = new Solution0215_KthLargestElementInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,1,5,6,4], k = 2
        // Output: 5
        int[] nums = new int[]{3, 2, 1, 5, 6, 4};
        int k = 2;
        int expected = 5;

        int actual = solution.findKthLargest(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,2,3,1,2,4,5,5,6], k = 4
        // Output: 4
        int[] nums = new int[]{3, 2, 3, 1, 2, 4, 5, 5, 6};
        int k = 4;
        int expected = 4;

        int actual = solution.findKthLargest(nums, k);

        assertEquals(expected, actual);
    }
}
