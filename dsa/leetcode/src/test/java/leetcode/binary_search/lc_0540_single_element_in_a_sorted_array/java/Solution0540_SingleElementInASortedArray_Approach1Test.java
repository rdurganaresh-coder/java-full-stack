package leetcode.binary_search.lc_0540_single_element_in_a_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0540_SingleElementInASortedArray_Approach1}.
 * Problem: Single Element in a Sorted Array - https://leetcode.com/problems/single-element-in-a-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0540_SingleElementInASortedArray_Approach1Test {

    private final Solution0540_SingleElementInASortedArray_Approach1 solution = new Solution0540_SingleElementInASortedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,3,3,4,4,8,8]
        // Output: 2
        int[] nums = new int[]{1, 1, 2, 3, 3, 4, 4, 8, 8};
        int expected = 2;

        int actual = solution.singleNonDuplicate(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3,7,7,10,11,11]
        // Output: 10
        int[] nums = new int[]{3, 3, 7, 7, 10, 11, 11};
        int expected = 10;

        int actual = solution.singleNonDuplicate(nums);

        assertEquals(expected, actual);
    }
}
