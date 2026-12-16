package leetcode.arrays.lc_1968_array_with_elements_not_equal_to_average_of_neighbors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2}.
 * Problem: Array With Elements Not Equal to Average of Neighbors - https://leetcode.com/problems/array-with-elements-not-equal-to-average-of-neighbors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2Test {

    private final Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2 solution = new Solution1968_ArrayWithElementsNotEqualToAverageOfNeighbors_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: [1,2,4,5,3]
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int[] expected = new int[]{1, 2, 4, 5, 3};

        int[] actual = solution.rearrangeArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,2,0,9,7]
        // Output: [9,7,6,2,0]
        int[] nums = new int[]{6, 2, 0, 9, 7};
        int[] expected = new int[]{9, 7, 6, 2, 0};

        int[] actual = solution.rearrangeArray(nums);

        assertArrayEquals(expected, actual);
    }
}
