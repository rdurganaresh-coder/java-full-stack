package leetcode.arrays.lc_3379_transformed_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3379_TransformedArray_Approach1}.
 * Problem: Transformed Array - https://leetcode.com/problems/transformed-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3379_TransformedArray_Approach1Test {

    private final Solution3379_TransformedArray_Approach1 solution = new Solution3379_TransformedArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,-2,1,1]
        // Output: [1,1,1,3]
        int[] nums = new int[]{3, -2, 1, 1};
        int[] expected = new int[]{1, 1, 1, 3};

        int[] actual = solution.constructTransformedArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,4,-1]
        // Output: [-1,-1,4]
        int[] nums = new int[]{-1, 4, -1};
        int[] expected = new int[]{-1, -1, 4};

        int[] actual = solution.constructTransformedArray(nums);

        assertArrayEquals(expected, actual);
    }
}
