package leetcode.arrays.lc_2870_minimum_number_of_operations_to_make_array_empty.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty}.
 * Problem: Minimum Number of Operations to Make Array Empty - https://leetcode.com/problems/minimum-number-of-operations-to-make-array-empty/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2870_MinimumNumberOfOperationsToMakeArrayEmptyTest {

    private final Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty solution = new Solution2870_MinimumNumberOfOperationsToMakeArrayEmpty();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,3,2,2,4,2,3,4]
        // Output: 4
        int[] nums = new int[]{2, 3, 3, 2, 2, 4, 2, 3, 4};
        int expected = 4;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,2,2,3,3]
        // Output: -1
        int[] nums = new int[]{2, 1, 2, 2, 3, 3};
        int expected = -1;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
