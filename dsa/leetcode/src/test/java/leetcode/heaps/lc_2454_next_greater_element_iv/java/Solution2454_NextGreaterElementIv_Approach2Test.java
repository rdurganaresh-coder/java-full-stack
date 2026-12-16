package leetcode.heaps.lc_2454_next_greater_element_iv.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2454_NextGreaterElementIv_Approach2}.
 * Problem: Next Greater Element IV - https://leetcode.com/problems/next-greater-element-iv/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2454_NextGreaterElementIv_Approach2Test {

    private final Solution2454_NextGreaterElementIv_Approach2 solution = new Solution2454_NextGreaterElementIv_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,0,9,6]
        // Output: [9,6,6,-1,-1]
        int[] nums = new int[]{2, 4, 0, 9, 6};
        int[] expected = new int[]{9, 6, 6, -1, -1};

        int[] actual = solution.secondGreaterElement(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,3]
        // Output: [-1,-1]
        int[] nums = new int[]{3, 3};
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.secondGreaterElement(nums);

        assertArrayEquals(expected, actual);
    }
}
