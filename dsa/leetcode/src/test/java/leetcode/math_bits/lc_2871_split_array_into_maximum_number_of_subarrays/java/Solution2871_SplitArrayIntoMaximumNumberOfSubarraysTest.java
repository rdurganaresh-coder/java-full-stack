package leetcode.math_bits.lc_2871_split_array_into_maximum_number_of_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2871_SplitArrayIntoMaximumNumberOfSubarrays}.
 * Problem: Split Array Into Maximum Number of Subarrays - https://leetcode.com/problems/split-array-into-maximum-number-of-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2871_SplitArrayIntoMaximumNumberOfSubarraysTest {

    private final Solution2871_SplitArrayIntoMaximumNumberOfSubarrays solution = new Solution2871_SplitArrayIntoMaximumNumberOfSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,2,0,1,2]
        // Output: 3
        int[] nums = new int[]{1, 0, 2, 0, 1, 2};
        int expected = 3;

        int actual = solution.maxSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,7,1,3]
        // Output: 1
        int[] nums = new int[]{5, 7, 1, 3};
        int expected = 1;

        int actual = solution.maxSubarrays(nums);

        assertEquals(expected, actual);
    }
}
