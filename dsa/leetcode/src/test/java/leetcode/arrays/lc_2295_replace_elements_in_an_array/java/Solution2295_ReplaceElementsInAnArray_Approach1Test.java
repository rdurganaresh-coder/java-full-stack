package leetcode.arrays.lc_2295_replace_elements_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2295_ReplaceElementsInAnArray_Approach1}.
 * Problem: Replace Elements in an Array - https://leetcode.com/problems/replace-elements-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2295_ReplaceElementsInAnArray_Approach1Test {

    private final Solution2295_ReplaceElementsInAnArray_Approach1 solution = new Solution2295_ReplaceElementsInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,4,6], operations = [[1,3],[4,7],[6,1]]
        // Output: [3,2,7,1]
        int[] nums = new int[]{1, 2, 4, 6};
        int[][] operations = new int[][]{{1, 3}, {4, 7}, {6, 1}};
        int[] expected = new int[]{3, 2, 7, 1};

        int[] actual = solution.arrayChange(nums, operations);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2], operations = [[1,3],[2,1],[3,2]]
        // Output: [2,1]
        int[] nums = new int[]{1, 2};
        int[][] operations = new int[][]{{1, 3}, {2, 1}, {3, 2}};
        int[] expected = new int[]{2, 1};

        int[] actual = solution.arrayChange(nums, operations);

        assertArrayEquals(expected, actual);
    }
}
