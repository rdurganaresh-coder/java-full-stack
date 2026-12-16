package leetcode.arrays.lc_3576_transform_array_to_all_equal_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3576_TransformArrayToAllEqualElements_Approach3}.
 * Problem: Transform Array to All Equal Elements - https://leetcode.com/problems/transform-array-to-all-equal-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3576_TransformArrayToAllEqualElements_Approach3Test {

    private final Solution3576_TransformArrayToAllEqualElements_Approach3 solution = new Solution3576_TransformArrayToAllEqualElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,-1,1,-1,1], k = 3
        // Output: true
        int[] nums = new int[]{1, -1, 1, -1, 1};
        int k = 3;
        boolean expected = true;

        boolean actual = solution.canMakeEqual(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,-1,-1,1,1,1], k = 5
        // Output: false
        int[] nums = new int[]{-1, -1, -1, 1, 1, 1};
        int k = 5;
        boolean expected = false;

        boolean actual = solution.canMakeEqual(nums, k);

        assertEquals(expected, actual);
    }
}
