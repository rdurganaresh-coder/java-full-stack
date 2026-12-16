package leetcode.two_pointers.lc_1764_form_array_by_concatenating_subarrays_of_another_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray}.
 * Problem: Form Array by Concatenating Subarrays of Another Array - https://leetcode.com/problems/form-array-by-concatenating-subarrays-of-another-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArrayTest {

    private final Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray solution = new Solution1764_FormArrayByConcatenatingSubarraysOfAnotherArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  groups = [[1,-1,-1],[3,-2,0]], nums = [1,-1,0,1,-1,-1,3,-2,0]
        // Output: true
        int[][] groups = new int[][]{{1, -1, -1}, {3, -2, 0}};
        int[] nums = new int[]{1, -1, 0, 1, -1, -1, 3, -2, 0};
        boolean expected = true;

        boolean actual = solution.canChoose(groups, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  groups = [[10,-2],[1,2,3,4]], nums = [1,2,3,4,10,-2]
        // Output: false
        int[][] groups = new int[][]{{10, -2}, {1, 2, 3, 4}};
        int[] nums = new int[]{1, 2, 3, 4, 10, -2};
        boolean expected = false;

        boolean actual = solution.canChoose(groups, nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  groups = [[1,2,3],[3,4]], nums = [7,7,1,2,3,4,7,7]
        // Output: false
        int[][] groups = new int[][]{{1, 2, 3}, {3, 4}};
        int[] nums = new int[]{7, 7, 1, 2, 3, 4, 7, 7};
        boolean expected = false;

        boolean actual = solution.canChoose(groups, nums);

        assertEquals(expected, actual);
    }
}
