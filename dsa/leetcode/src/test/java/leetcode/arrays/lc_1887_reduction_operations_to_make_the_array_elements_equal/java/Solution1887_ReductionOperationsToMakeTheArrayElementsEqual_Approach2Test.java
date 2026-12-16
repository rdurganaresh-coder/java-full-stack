package leetcode.arrays.lc_1887_reduction_operations_to_make_the_array_elements_equal.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2}.
 * Problem: Reduction Operations to Make the Array Elements Equal - https://leetcode.com/problems/reduction-operations-to-make-the-array-elements-equal/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2Test {

    private final Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2 solution = new Solution1887_ReductionOperationsToMakeTheArrayElementsEqual_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,1,3]
        // Output: 3
        int[] nums = new int[]{5, 1, 3};
        int expected = 3;

        int actual = solution.reductionOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1};
        int expected = 0;

        int actual = solution.reductionOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,2,2,3]
        // Output: 4
        int[] nums = new int[]{1, 1, 2, 2, 3};
        int expected = 4;

        int actual = solution.reductionOperations(nums);

        assertEquals(expected, actual);
    }
}
