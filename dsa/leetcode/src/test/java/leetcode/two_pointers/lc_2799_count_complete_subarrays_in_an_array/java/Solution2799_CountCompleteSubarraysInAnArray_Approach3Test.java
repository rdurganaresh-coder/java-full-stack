package leetcode.two_pointers.lc_2799_count_complete_subarrays_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2799_CountCompleteSubarraysInAnArray_Approach3}.
 * Problem: Count Complete Subarrays in an Array - https://leetcode.com/problems/count-complete-subarrays-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2799_CountCompleteSubarraysInAnArray_Approach3Test {

    private final Solution2799_CountCompleteSubarraysInAnArray_Approach3 solution = new Solution2799_CountCompleteSubarraysInAnArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,1,2,2]
        // Output: 4
        int[] nums = new int[]{1, 3, 1, 2, 2};
        int expected = 4;

        int actual = solution.countCompleteSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,5,5]
        // Output: 10
        int[] nums = new int[]{5, 5, 5, 5};
        int expected = 10;

        int actual = solution.countCompleteSubarrays(nums);

        assertEquals(expected, actual);
    }
}
