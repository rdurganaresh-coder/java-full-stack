package leetcode.arrays.lc_2395_find_subarrays_with_equal_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2395_FindSubarraysWithEqualSum_Approach1}.
 * Problem: Find Subarrays With Equal Sum - https://leetcode.com/problems/find-subarrays-with-equal-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2395_FindSubarraysWithEqualSum_Approach1Test {

    private final Solution2395_FindSubarraysWithEqualSum_Approach1 solution = new Solution2395_FindSubarraysWithEqualSum_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,4]
        // Output: true
        int[] nums = new int[]{4, 2, 4};
        boolean expected = true;

        boolean actual = solution.findSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,5]
        // Output: false
        int[] nums = new int[]{1, 2, 3, 4, 5};
        boolean expected = false;

        boolean actual = solution.findSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,0,0]
        // Output: true
        int[] nums = new int[]{0, 0, 0};
        boolean expected = true;

        boolean actual = solution.findSubarrays(nums);

        assertEquals(expected, actual);
    }
}
