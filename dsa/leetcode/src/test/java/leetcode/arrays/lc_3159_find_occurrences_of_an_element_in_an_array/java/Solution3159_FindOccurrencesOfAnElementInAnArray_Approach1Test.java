package leetcode.arrays.lc_3159_find_occurrences_of_an_element_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1}.
 * Problem: Find Occurrences of an Element in an Array - https://leetcode.com/problems/find-occurrences-of-an-element-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1Test {

    private final Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1 solution = new Solution3159_FindOccurrencesOfAnElementInAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1,7], queries = [1,3,2,4], x = 1
        // Output: [0,-1,2,-1]
        int[] nums = new int[]{1, 3, 1, 7};
        int[] queries = new int[]{1, 3, 2, 4};
        int x = 1;
        int[] expected = new int[]{0, -1, 2, -1};

        int[] actual = solution.occurrencesOfElement(nums, queries, x);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3], queries = [10], x = 5
        // Output: [-1]
        int[] nums = new int[]{1, 2, 3};
        int[] queries = new int[]{10};
        int x = 5;
        int[] expected = new int[]{-1};

        int[] actual = solution.occurrencesOfElement(nums, queries, x);

        assertArrayEquals(expected, actual);
    }
}
