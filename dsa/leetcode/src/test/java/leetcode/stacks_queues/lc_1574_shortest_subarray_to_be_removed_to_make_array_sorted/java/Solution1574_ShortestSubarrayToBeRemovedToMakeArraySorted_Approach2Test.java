package leetcode.stacks_queues.lc_1574_shortest_subarray_to_be_removed_to_make_array_sorted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2}.
 * Problem: Shortest Subarray to be Removed to Make Array Sorted - https://leetcode.com/problems/shortest-subarray-to-be-removed-to-make-array-sorted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2Test {

    private final Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2 solution = new Solution1574_ShortestSubarrayToBeRemovedToMakeArraySorted_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,3,10,4,2,3,5]
        // Output: 3
        int[] arr = new int[]{1, 2, 3, 10, 4, 2, 3, 5};
        int expected = 3;

        int actual = solution.findLengthOfShortestSubarray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [5,4,3,2,1]
        // Output: 4
        int[] arr = new int[]{5, 4, 3, 2, 1};
        int expected = 4;

        int actual = solution.findLengthOfShortestSubarray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [1,2,3]
        // Output: 0
        int[] arr = new int[]{1, 2, 3};
        int expected = 0;

        int actual = solution.findLengthOfShortestSubarray(arr);

        assertEquals(expected, actual);
    }
}
