package leetcode.heaps.lc_2762_continuous_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2762_ContinuousSubarrays_Approach3}.
 * Problem: Continuous Subarrays - https://leetcode.com/problems/continuous-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2762_ContinuousSubarrays_Approach3Test {

    private final Solution2762_ContinuousSubarrays_Approach3 solution = new Solution2762_ContinuousSubarrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [5,4,2,4]
        // Output: 8
        int[] nums = new int[]{5, 4, 2, 4};
        long expected = 8L;

        long actual = solution.continuousSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3]
        // Output: 6
        int[] nums = new int[]{1, 2, 3};
        long expected = 6L;

        long actual = solution.continuousSubarrays(nums);

        assertEquals(expected, actual);
    }
}
