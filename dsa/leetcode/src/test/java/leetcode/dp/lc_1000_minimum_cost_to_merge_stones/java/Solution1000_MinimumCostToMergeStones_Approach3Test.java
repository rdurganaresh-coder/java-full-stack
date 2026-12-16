package leetcode.dp.lc_1000_minimum_cost_to_merge_stones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1000_MinimumCostToMergeStones_Approach3}.
 * Problem: Minimum Cost to Merge Stones - https://leetcode.com/problems/minimum-cost-to-merge-stones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1000_MinimumCostToMergeStones_Approach3Test {

    private final Solution1000_MinimumCostToMergeStones_Approach3 solution = new Solution1000_MinimumCostToMergeStones_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [3,2,4,1], k = 2
        // Output: 20
        int[] stones = new int[]{3, 2, 4, 1};
        int k = 2;
        int expected = 20;

        int actual = solution.mergeStones(stones, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [3,2,4,1], k = 3
        // Output: -1
        int[] stones = new int[]{3, 2, 4, 1};
        int k = 3;
        int expected = -1;

        int actual = solution.mergeStones(stones, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  stones = [3,5,1,2,6], k = 3
        // Output: 25
        int[] stones = new int[]{3, 5, 1, 2, 6};
        int k = 3;
        int expected = 25;

        int actual = solution.mergeStones(stones, k);

        assertEquals(expected, actual);
    }
}
