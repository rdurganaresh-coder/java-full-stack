package leetcode.math_bits.lc_3012_minimize_length_of_array_using_operations.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3012_MinimizeLengthOfArrayUsingOperations}.
 * Problem: Minimize Length of Array Using Operations - https://leetcode.com/problems/minimize-length-of-array-using-operations/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3012_MinimizeLengthOfArrayUsingOperationsTest {

    private final Solution3012_MinimizeLengthOfArrayUsingOperations solution = new Solution3012_MinimizeLengthOfArrayUsingOperations();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,3,1]
        // Output: 1
        int[] nums = new int[]{1, 4, 3, 1};
        int expected = 1;

        int actual = solution.minimumArrayLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,5,10,5]
        // Output: 2
        int[] nums = new int[]{5, 5, 5, 10, 5};
        int expected = 2;

        int actual = solution.minimumArrayLength(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,3,4]
        // Output: 1
        int[] nums = new int[]{2, 3, 4};
        int expected = 1;

        int actual = solution.minimumArrayLength(nums);

        assertEquals(expected, actual);
    }
}
