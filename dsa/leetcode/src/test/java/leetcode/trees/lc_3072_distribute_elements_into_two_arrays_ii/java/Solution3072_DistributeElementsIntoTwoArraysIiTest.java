package leetcode.trees.lc_3072_distribute_elements_into_two_arrays_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3072_DistributeElementsIntoTwoArraysIi}.
 * Problem: Distribute Elements Into Two Arrays II - https://leetcode.com/problems/distribute-elements-into-two-arrays-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3072_DistributeElementsIntoTwoArraysIiTest {

    private final Solution3072_DistributeElementsIntoTwoArraysIi solution = new Solution3072_DistributeElementsIntoTwoArraysIi();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,3]
        // Output: [2,3,1,3]
        int[] nums = new int[]{2, 1, 3, 3};
        int[] expected = new int[]{2, 3, 1, 3};

        int[] actual = solution.resultArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,14,3,1,2]
        // Output: [5,3,1,2,14]
        int[] nums = new int[]{5, 14, 3, 1, 2};
        int[] expected = new int[]{5, 3, 1, 2, 14};

        int[] actual = solution.resultArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,3,3,3]
        // Output: [3,3,3,3]
        int[] nums = new int[]{3, 3, 3, 3};
        int[] expected = new int[]{3, 3, 3, 3};

        int[] actual = solution.resultArray(nums);

        assertArrayEquals(expected, actual);
    }
}
