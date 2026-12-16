package leetcode.dp.lc_3287_find_the_maximum_sequence_value_of_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3287_FindTheMaximumSequenceValueOfArray}.
 * Problem: Find the Maximum Sequence Value of Array - https://leetcode.com/problems/find-the-maximum-sequence-value-of-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3287_FindTheMaximumSequenceValueOfArrayTest {

    private final Solution3287_FindTheMaximumSequenceValueOfArray solution = new Solution3287_FindTheMaximumSequenceValueOfArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,6,7], k = 1
        // Output: 5
        int[] nums = new int[]{2, 6, 7};
        int k = 1;
        int expected = 5;

        int actual = solution.maxValue(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,2,5,6,7], k = 2
        // Output: 2
        int[] nums = new int[]{4, 2, 5, 6, 7};
        int k = 2;
        int expected = 2;

        int actual = solution.maxValue(nums, k);

        assertEquals(expected, actual);
    }
}
