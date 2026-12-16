package leetcode.two_pointers.lc_2149_rearrange_array_elements_by_sign.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2149_RearrangeArrayElementsBySign_Approach1}.
 * Problem: Rearrange Array Elements by Sign - https://leetcode.com/problems/rearrange-array-elements-by-sign/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2149_RearrangeArrayElementsBySign_Approach1Test {

    private final Solution2149_RearrangeArrayElementsBySign_Approach1 solution = new Solution2149_RearrangeArrayElementsBySign_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,-2,-5,2,-4]
        // Output: [3,-2,1,-5,2,-4]
        int[] nums = new int[]{3, 1, -2, -5, 2, -4};
        int[] expected = new int[]{3, -2, 1, -5, 2, -4};

        int[] actual = solution.rearrangeArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,1]
        // Output: [1,-1]
        int[] nums = new int[]{-1, 1};
        int[] expected = new int[]{1, -1};

        int[] actual = solution.rearrangeArray(nums);

        assertArrayEquals(expected, actual);
    }
}
