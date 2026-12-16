package leetcode.binary_search.lc_2529_maximum_count_of_positive_integer_and_negative_integer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2}.
 * Problem: Maximum Count of Positive Integer and Negative Integer - https://leetcode.com/problems/maximum-count-of-positive-integer-and-negative-integer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2Test {

    private final Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2 solution = new Solution2529_MaximumCountOfPositiveIntegerAndNegativeInteger_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-2,-1,-1,1,2,3]
        // Output: 3
        int[] nums = new int[]{-2, -1, -1, 1, 2, 3};
        int expected = 3;

        int actual = solution.maximumCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-3,-2,-1,0,0,1,2]
        // Output: 3
        int[] nums = new int[]{-3, -2, -1, 0, 0, 1, 2};
        int expected = 3;

        int actual = solution.maximumCount(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,20,66,1314]
        // Output: 4
        int[] nums = new int[]{5, 20, 66, 1314};
        int expected = 4;

        int actual = solution.maximumCount(nums);

        assertEquals(expected, actual);
    }
}
