package leetcode.dp.lc_1477_find_two_non_overlapping_sub_arrays_each_with_target_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2}.
 * Problem: Find Two Non-overlapping Sub-arrays Each With Target Sum - https://leetcode.com/problems/find-two-non-overlapping-sub-arrays-each-with-target-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2Test {

    private final Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2 solution = new Solution1477_FindTwoNonOverlappingSubArraysEachWithTargetSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [3,2,2,4,3], target = 3
        // Output: 2
        int[] arr = new int[]{3, 2, 2, 4, 3};
        int target = 3;
        int expected = 2;

        int actual = solution.minSumOfLengths(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [7,3,4,7], target = 7
        // Output: 2
        int[] arr = new int[]{7, 3, 4, 7};
        int target = 7;
        int expected = 2;

        int actual = solution.minSumOfLengths(arr, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [4,3,2,6,2,3,4], target = 6
        // Output: -1
        int[] arr = new int[]{4, 3, 2, 6, 2, 3, 4};
        int target = 6;
        int expected = -1;

        int actual = solution.minSumOfLengths(arr, target);

        assertEquals(expected, actual);
    }
}
