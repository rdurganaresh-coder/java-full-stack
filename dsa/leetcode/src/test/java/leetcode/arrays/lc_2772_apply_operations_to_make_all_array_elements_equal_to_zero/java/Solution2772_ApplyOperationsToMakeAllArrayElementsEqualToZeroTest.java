package leetcode.arrays.lc_2772_apply_operations_to_make_all_array_elements_equal_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero}.
 * Problem: Apply Operations to Make All Array Elements Equal to Zero - https://leetcode.com/problems/apply-operations-to-make-all-array-elements-equal-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZeroTest {

    private final Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero solution = new Solution2772_ApplyOperationsToMakeAllArrayElementsEqualToZero();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,3,1,1,0], k = 3
        // Output: true
        int[] nums = new int[]{2, 2, 3, 1, 1, 0};
        int k = 3;
        boolean expected = true;

        boolean actual = solution.checkArray(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3,1,1], k = 2
        // Output: false
        int[] nums = new int[]{1, 3, 1, 1};
        int k = 2;
        boolean expected = false;

        boolean actual = solution.checkArray(nums, k);

        assertEquals(expected, actual);
    }
}
