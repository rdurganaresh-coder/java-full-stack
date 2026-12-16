package leetcode.two_pointers.lc_2903_find_indices_with_index_and_value_difference_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3}.
 * Problem: Find Indices With Index and Value Difference I - https://leetcode.com/problems/find-indices-with-index-and-value-difference-i/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3Test {

    private final Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3 solution = new Solution2903_FindIndicesWithIndexAndValueDifferenceI_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,1,4,1], indexDifference = 2, valueDifference = 4
        // Output: [0,3]
        int[] nums = new int[]{5, 1, 4, 1};
        int indexDifference = 2;
        int valueDifference = 4;
        int[] expected = new int[]{0, 3};

        int[] actual = solution.findIndices(nums, indexDifference, valueDifference);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1], indexDifference = 0, valueDifference = 0
        // Output: [0,0]
        int[] nums = new int[]{2, 1};
        int indexDifference = 0;
        int valueDifference = 0;
        int[] expected = new int[]{0, 0};

        int[] actual = solution.findIndices(nums, indexDifference, valueDifference);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], indexDifference = 2, valueDifference = 4
        // Output: [-1,-1]
        int[] nums = new int[]{1, 2, 3};
        int indexDifference = 2;
        int valueDifference = 4;
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.findIndices(nums, indexDifference, valueDifference);

        assertArrayEquals(expected, actual);
    }
}
