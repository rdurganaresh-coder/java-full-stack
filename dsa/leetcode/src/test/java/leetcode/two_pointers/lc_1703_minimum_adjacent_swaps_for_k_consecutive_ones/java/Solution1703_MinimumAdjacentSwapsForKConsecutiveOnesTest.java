package leetcode.two_pointers.lc_1703_minimum_adjacent_swaps_for_k_consecutive_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes}.
 * Problem: Minimum Adjacent Swaps for K Consecutive Ones - https://leetcode.com/problems/minimum-adjacent-swaps-for-k-consecutive-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1703_MinimumAdjacentSwapsForKConsecutiveOnesTest {

    private final Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes solution = new Solution1703_MinimumAdjacentSwapsForKConsecutiveOnes();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,0,0,1,0,1], k = 2
        // Output: 1
        int[] nums = new int[]{1, 0, 0, 1, 0, 1};
        int k = 2;
        int expected = 1;

        int actual = solution.minMoves(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,0,0,0,0,0,1,1], k = 3
        // Output: 5
        int[] nums = new int[]{1, 0, 0, 0, 0, 0, 1, 1};
        int k = 3;
        int expected = 5;

        int actual = solution.minMoves(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,1,0,1], k = 2
        // Output: 0
        int[] nums = new int[]{1, 1, 0, 1};
        int k = 2;
        int expected = 0;

        int actual = solution.minMoves(nums, k);

        assertEquals(expected, actual);
    }
}
