package leetcode.arrays.lc_2966_divide_array_into_arrays_with_max_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3}.
 * Problem: Divide Array Into Arrays With Max Difference - https://leetcode.com/problems/divide-array-into-arrays-with-max-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3Test {

    private final Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3 solution = new Solution2966_DivideArrayIntoArraysWithMaxDifference_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,4,8,7,9,3,5,1], k = 2
        // Output: [[1,1,3],[3,4,5],[7,8,9]]
        int[] nums = new int[]{1, 3, 4, 8, 7, 9, 3, 5, 1};
        int k = 2;
        List<List<Integer>> expected = List.of(List.of(1, 1, 3), List.of(3, 4, 5), List.of(7, 8, 9));

        List<List<Integer>> actual = solution.divideArray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,2,2,5,2], k = 2
        // Output: []
        int[] nums = new int[]{2, 4, 2, 2, 5, 2};
        int k = 2;
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.divideArray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,2,9,8,2,12,7,12,10,5,8,5,5,7,9,2,5,11], k = 14
        // Output: [[2,2,2],[4,5,5],[5,5,7],[7,8,8],[9,9,10],[11,12,12]]
        int[] nums = new int[]{4, 2, 9, 8, 2, 12, 7, 12, 10, 5, 8, 5, 5, 7, 9, 2, 5, 11};
        int k = 14;
        List<List<Integer>> expected = List.of(List.of(2, 2, 2), List.of(4, 5, 5), List.of(5, 5, 7), List.of(7, 8, 8), List.of(9, 9, 10), List.of(11, 12, 12));

        List<List<Integer>> actual = solution.divideArray(nums, k);

        assertEquals(expected, actual);
    }
}
