package leetcode.arrays.lc_1827_minimum_operations_to_make_the_array_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1827_MinimumOperationsToMakeTheArrayIncreasing}.
 * Problem: Minimum Operations to Make the Array Increasing - https://leetcode.com/problems/minimum-operations-to-make-the-array-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1827_MinimumOperationsToMakeTheArrayIncreasingTest {

    private final Solution1827_MinimumOperationsToMakeTheArrayIncreasing solution = new Solution1827_MinimumOperationsToMakeTheArrayIncreasing();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1]
        // Output: 3
        int[] nums = new int[]{1, 1, 1};
        int expected = 3;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,5,2,4,1]
        // Output: 14
        int[] nums = new int[]{1, 5, 2, 4, 1};
        int expected = 14;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [8]
        // Output: 0
        int[] nums = new int[]{8};
        int expected = 0;

        int actual = solution.minOperations(nums);

        assertEquals(expected, actual);
    }
}
