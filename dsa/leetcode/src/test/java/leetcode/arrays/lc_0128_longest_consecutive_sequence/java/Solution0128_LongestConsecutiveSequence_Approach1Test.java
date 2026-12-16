package leetcode.arrays.lc_0128_longest_consecutive_sequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0128_LongestConsecutiveSequence_Approach1}.
 * Problem: Longest Consecutive Sequence - https://leetcode.com/problems/longest-consecutive-sequence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0128_LongestConsecutiveSequence_Approach1Test {

    private final Solution0128_LongestConsecutiveSequence_Approach1 solution = new Solution0128_LongestConsecutiveSequence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [100,4,200,1,3,2]
        // Output: 4
        int[] nums = new int[]{100, 4, 200, 1, 3, 2};
        int expected = 4;

        int actual = solution.longestConsecutive(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,3,7,2,5,8,4,6,0,1]
        // Output: 9
        int[] nums = new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1};
        int expected = 9;

        int actual = solution.longestConsecutive(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,0,1,2]
        // Output: 3
        int[] nums = new int[]{1, 0, 1, 2};
        int expected = 3;

        int actual = solution.longestConsecutive(nums);

        assertEquals(expected, actual);
    }
}
