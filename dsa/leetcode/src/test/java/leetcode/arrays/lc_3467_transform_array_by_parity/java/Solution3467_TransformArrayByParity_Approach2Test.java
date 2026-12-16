package leetcode.arrays.lc_3467_transform_array_by_parity.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3467_TransformArrayByParity_Approach2}.
 * Problem: Transform Array by Parity - https://leetcode.com/problems/transform-array-by-parity/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3467_TransformArrayByParity_Approach2Test {

    private final Solution3467_TransformArrayByParity_Approach2 solution = new Solution3467_TransformArrayByParity_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,2,1]
        // Output: [0,0,1,1]
        int[] nums = new int[]{4, 3, 2, 1};
        int[] expected = new int[]{0, 0, 1, 1};

        int[] actual = solution.transformArray(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,1,4,2]
        // Output: [0,0,1,1,1]
        int[] nums = new int[]{1, 5, 1, 4, 2};
        int[] expected = new int[]{0, 0, 1, 1, 1};

        int[] actual = solution.transformArray(nums);

        assertArrayEquals(expected, actual);
    }
}
