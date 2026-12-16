package leetcode.arrays.lc_2845_count_of_interesting_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2845_CountOfInterestingSubarrays_Approach1}.
 * Problem: Count of Interesting Subarrays - https://leetcode.com/problems/count-of-interesting-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2845_CountOfInterestingSubarrays_Approach1Test {

    private final Solution2845_CountOfInterestingSubarrays_Approach1 solution = new Solution2845_CountOfInterestingSubarrays_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,4], modulo = 2, k = 1
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(3, 2, 4));
        int modulo = 2;
        int k = 1;
        long expected = 3L;

        long actual = solution.countInterestingSubarrays(nums, modulo, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,9,6], modulo = 3, k = 0
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(3, 1, 9, 6));
        int modulo = 3;
        int k = 0;
        long expected = 2L;

        long actual = solution.countInterestingSubarrays(nums, modulo, k);

        assertEquals(expected, actual);
    }
}
