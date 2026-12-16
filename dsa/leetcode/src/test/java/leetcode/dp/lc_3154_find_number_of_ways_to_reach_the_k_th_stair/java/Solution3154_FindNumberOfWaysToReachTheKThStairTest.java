package leetcode.dp.lc_3154_find_number_of_ways_to_reach_the_k_th_stair.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3154_FindNumberOfWaysToReachTheKThStair}.
 * Problem: Find Number of Ways to Reach the K-th Stair - https://leetcode.com/problems/find-number-of-ways-to-reach-the-k-th-stair/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3154_FindNumberOfWaysToReachTheKThStairTest {

    private final Solution3154_FindNumberOfWaysToReachTheKThStair solution = new Solution3154_FindNumberOfWaysToReachTheKThStair();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  k = 0
        // Output: 2
        int k = 0;
        int expected = 2;

        int actual = solution.waysToReachStair(k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  k = 1
        // Output: 4
        int k = 1;
        int expected = 4;

        int actual = solution.waysToReachStair(k);

        assertEquals(expected, actual);
    }
}
