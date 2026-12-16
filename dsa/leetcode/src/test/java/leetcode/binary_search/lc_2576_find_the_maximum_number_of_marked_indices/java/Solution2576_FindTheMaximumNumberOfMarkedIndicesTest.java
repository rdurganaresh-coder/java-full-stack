package leetcode.binary_search.lc_2576_find_the_maximum_number_of_marked_indices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2576_FindTheMaximumNumberOfMarkedIndices}.
 * Problem: Find the Maximum Number of Marked Indices - https://leetcode.com/problems/find-the-maximum-number-of-marked-indices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2576_FindTheMaximumNumberOfMarkedIndicesTest {

    private final Solution2576_FindTheMaximumNumberOfMarkedIndices solution = new Solution2576_FindTheMaximumNumberOfMarkedIndices();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,5,2,4]
        // Output: 2
        int[] nums = new int[]{3, 5, 2, 4};
        int expected = 2;

        int actual = solution.maxNumOfMarkedIndices(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,2,5,4]
        // Output: 4
        int[] nums = new int[]{9, 2, 5, 4};
        int expected = 4;

        int actual = solution.maxNumOfMarkedIndices(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [7,6,8]
        // Output: 0
        int[] nums = new int[]{7, 6, 8};
        int expected = 0;

        int actual = solution.maxNumOfMarkedIndices(nums);

        assertEquals(expected, actual);
    }
}
