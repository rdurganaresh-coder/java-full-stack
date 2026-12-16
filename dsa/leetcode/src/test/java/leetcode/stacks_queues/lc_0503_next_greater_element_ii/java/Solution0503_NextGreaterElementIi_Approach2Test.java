package leetcode.stacks_queues.lc_0503_next_greater_element_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0503_NextGreaterElementIi_Approach2}.
 * Problem: Next Greater Element II - https://leetcode.com/problems/next-greater-element-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0503_NextGreaterElementIi_Approach2Test {

    private final Solution0503_NextGreaterElementIi_Approach2 solution = new Solution0503_NextGreaterElementIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1]
        // Output: [2,-1,2]
        int[] nums = new int[]{1, 2, 1};
        int[] expected = new int[]{2, -1, 2};

        int[] actual = solution.nextGreaterElements(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,3]
        // Output: [2,3,4,-1,4]
        int[] nums = new int[]{1, 2, 3, 4, 3};
        int[] expected = new int[]{2, 3, 4, -1, 4};

        int[] actual = solution.nextGreaterElements(nums);

        assertArrayEquals(expected, actual);
    }
}
