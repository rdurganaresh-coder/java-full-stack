package leetcode.two_pointers.lc_1850_minimum_adjacent_swaps_to_reach_the_kth_smallest_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1}.
 * Problem: Minimum Adjacent Swaps to Reach the Kth Smallest Number - https://leetcode.com/problems/minimum-adjacent-swaps-to-reach-the-kth-smallest-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1Test {

    private final Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1 solution = new Solution1850_MinimumAdjacentSwapsToReachTheKthSmallestNumber_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = "5489355142", k = 4
        // Output: 2
        String num = "5489355142";
        int k = 4;
        int expected = 2;

        int actual = solution.getMinSwaps(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = "11112", k = 4
        // Output: 4
        String num = "11112";
        int k = 4;
        int expected = 4;

        int actual = solution.getMinSwaps(num, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  num = "00123", k = 1
        // Output: 1
        String num = "00123";
        int k = 1;
        int expected = 1;

        int actual = solution.getMinSwaps(num, k);

        assertEquals(expected, actual);
    }
}
