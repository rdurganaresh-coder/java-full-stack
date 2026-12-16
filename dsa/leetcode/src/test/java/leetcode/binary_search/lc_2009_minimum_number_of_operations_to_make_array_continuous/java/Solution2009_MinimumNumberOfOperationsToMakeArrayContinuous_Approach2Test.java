package leetcode.binary_search.lc_2009_minimum_number_of_operations_to_make_array_continuous.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2}.
 * Problem: Minimum Number of Operations to Make Array Continuous - https://leetcode.com/problems/minimum-number-of-operations-to-make-array-continuous/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2Test {

    private final Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2 solution = new Solution2009_MinimumNumberOfOperationsToMakeArrayContinuous_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,5,3]
        // Output: 0
        int[] nums = new int[]{4, 2, 5, 3};
        int expected = 0;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,5,6]
        // Output: 1
        int[] nums = new int[]{1, 2, 3, 5, 6};
        int expected = 1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,10,100,1000]
        // Output: 3
        int[] nums = new int[]{1, 10, 100, 1000};
        int expected = 3;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
