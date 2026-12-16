package leetcode.binary_search.lc_2089_find_target_indices_after_sorting_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2089_FindTargetIndicesAfterSortingArray_Approach1}.
 * Problem: Find Target Indices After Sorting Array - https://leetcode.com/problems/find-target-indices-after-sorting-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2089_FindTargetIndicesAfterSortingArray_Approach1Test {

    private final Solution2089_FindTargetIndicesAfterSortingArray_Approach1 solution = new Solution2089_FindTargetIndicesAfterSortingArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,5,2,3], target = 2
        // Output: [1,2]
        int[] nums = new int[]{1, 2, 5, 2, 3};
        int target = 2;
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.targetIndices(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,5,2,3], target = 3
        // Output: [3]
        int[] nums = new int[]{1, 2, 5, 2, 3};
        int target = 3;
        List<Integer> expected = List.of(3);

        List<Integer> actual = solution.targetIndices(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,5,2,3], target = 5
        // Output: [4]
        int[] nums = new int[]{1, 2, 5, 2, 3};
        int target = 5;
        List<Integer> expected = List.of(4);

        List<Integer> actual = solution.targetIndices(nums, target);

        assertEquals(expected, actual);
    }
}
