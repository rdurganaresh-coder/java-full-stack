package leetcode.arrays.lc_3020_find_the_maximum_number_of_elements_in_subset.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2}.
 * Problem: Find the Maximum Number of Elements in Subset - https://leetcode.com/problems/find-the-maximum-number-of-elements-in-subset/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2Test {

    private final Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2 solution = new Solution3020_FindTheMaximumNumberOfElementsInSubset_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,4,1,2,2]
        // Output: 3
        int[] nums = new int[]{5, 4, 1, 2, 2};
        int expected = 3;

        int actual = solution.maximumLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,2,4]
        // Output: 1
        int[] nums = new int[]{1, 3, 2, 4};
        int expected = 1;

        int actual = solution.maximumLength(nums);

        assertEquals(expected, actual);
    }
}
