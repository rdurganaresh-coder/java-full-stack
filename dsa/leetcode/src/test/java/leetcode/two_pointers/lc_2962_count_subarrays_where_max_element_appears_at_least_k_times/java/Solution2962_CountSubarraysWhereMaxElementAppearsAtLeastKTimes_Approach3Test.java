package leetcode.two_pointers.lc_2962_count_subarrays_where_max_element_appears_at_least_k_times.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3}.
 * Problem: Count Subarrays Where Max Element Appears at Least K Times - https://leetcode.com/problems/count-subarrays-where-max-element-appears-at-least-k-times/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3Test {

    private final Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3 solution = new Solution2962_CountSubarraysWhereMaxElementAppearsAtLeastKTimes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,3,3], k = 2
        // Output: 6
        int[] nums = new int[]{1, 3, 2, 3, 3};
        int k = 2;
        long expected = 6L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,4,2,1], k = 3
        // Output: 0
        int[] nums = new int[]{1, 4, 2, 1};
        int k = 3;
        long expected = 0L;

        long actual = solution.countSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
