package leetcode.arrays.lc_3396_minimum_number_of_operations_to_make_elements_in_array_distinc.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2}.
 * Problem: Minimum Number of Operations to Make Elements in Array Distinct - https://leetcode.com/problems/minimum-number-of-operations-to-make-elements-in-array-distinct/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2Test {

    private final Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2 solution = new Solution3396_MinimumNumberOfOperationsToMakeElementsInArrayDistinct_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,2,3,3,5,7]
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4, 2, 3, 3, 5, 7};
        int expected = 2;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,5,6,4,4]
        // Output: 2
        int[] nums = new int[]{4, 5, 6, 4, 4};
        int expected = 2;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [6,7,8,9]
        // Output: 0
        int[] nums = new int[]{6, 7, 8, 9};
        int expected = 0;

        int actual = solution.minimumOperations(nums);

        assertEquals(expected, actual);
    }
}
