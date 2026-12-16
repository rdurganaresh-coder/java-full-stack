package leetcode.math_bits.lc_3101_count_alternating_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3101_CountAlternatingSubarrays}.
 * Problem: Count Alternating Subarrays - https://leetcode.com/problems/count-alternating-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3101_CountAlternatingSubarraysTest {

    private final Solution3101_CountAlternatingSubarrays solution = new Solution3101_CountAlternatingSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,1,1]
        // Output: 5
        int[] nums = new int[]{0, 1, 1, 1};
        long expected = 5L;

        long actual = solution.countAlternatingSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,1,0]
        // Output: 10
        int[] nums = new int[]{1, 0, 1, 0};
        long expected = 10L;

        long actual = solution.countAlternatingSubarrays(nums);

        assertEquals(expected, actual);
    }
}
