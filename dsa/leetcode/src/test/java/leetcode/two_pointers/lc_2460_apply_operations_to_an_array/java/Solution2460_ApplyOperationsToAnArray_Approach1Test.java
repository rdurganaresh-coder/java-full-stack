package leetcode.two_pointers.lc_2460_apply_operations_to_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2460_ApplyOperationsToAnArray_Approach1}.
 * Problem: Apply Operations to an Array - https://leetcode.com/problems/apply-operations-to-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2460_ApplyOperationsToAnArray_Approach1Test {

    private final Solution2460_ApplyOperationsToAnArray_Approach1 solution = new Solution2460_ApplyOperationsToAnArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,2,1,1,0]
        // Output: [1,4,2,0,0,0]
        int[] nums = new int[]{1, 2, 2, 1, 1, 0};
        int[] expected = new int[]{1, 4, 2, 0, 0, 0};

        int[] actual = solution.applyOperations(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1]
        // Output: [1,0]
        int[] nums = new int[]{0, 1};
        int[] expected = new int[]{1, 0};

        int[] actual = solution.applyOperations(nums);

        assertArrayEquals(expected, actual);
    }
}
