package leetcode.math_bits.lc_2654_minimum_number_of_operations_to_make_all_array_elements_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2}.
 * Problem: Minimum Number of Operations to Make All Array Elements Equal to 1 - https://leetcode.com/problems/minimum-number-of-operations-to-make-all-array-elements-equal-to-1/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2Test {

    private final Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2 solution = new Solution2654_MinimumNumberOfOperationsToMakeAllArrayElementsEqualTo1_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,6,3,4]
        // Output: 4
        int[] nums = new int[]{2, 6, 3, 4};
        int expected = 4;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,10,6,14]
        // Output: -1
        int[] nums = new int[]{2, 10, 6, 14};
        int expected = -1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
