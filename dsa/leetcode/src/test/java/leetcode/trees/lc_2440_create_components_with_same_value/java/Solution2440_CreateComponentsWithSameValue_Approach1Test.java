package leetcode.trees.lc_2440_create_components_with_same_value.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2440_CreateComponentsWithSameValue_Approach1}.
 * Problem: Create Components With Same Value - https://leetcode.com/problems/create-components-with-same-value/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2440_CreateComponentsWithSameValue_Approach1Test {

    private final Solution2440_CreateComponentsWithSameValue_Approach1 solution = new Solution2440_CreateComponentsWithSameValue_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]]
        // Output: 2
        int[] nums = new int[]{6, 2, 2, 2, 6};
        int[][] edges = new int[][]{{0, 1}, {1, 2}, {1, 3}, {3, 4}};
        int expected = 2;

        int actual = solution.componentValue(nums, edges);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2], edges = []
        // Output: 0
        int[] nums = new int[]{2};
        int[][] edges = new int[][]{};
        int expected = 0;

        int actual = solution.componentValue(nums, edges);

        assertEquals(expected, actual);
    }
}
