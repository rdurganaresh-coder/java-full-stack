package leetcode.dp.lc_1049_last_stone_weight_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1049_LastStoneWeightIi_Approach2}.
 * Problem: Last Stone Weight II - https://leetcode.com/problems/last-stone-weight-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1049_LastStoneWeightIi_Approach2Test {

    private final Solution1049_LastStoneWeightIi_Approach2 solution = new Solution1049_LastStoneWeightIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [2,7,4,1,8,1]
        // Output: 1
        int[] stones = new int[]{2, 7, 4, 1, 8, 1};
        int expected = 1;

        int actual = solution.lastStoneWeightII(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [31,26,33,21,40]
        // Output: 5
        int[] stones = new int[]{31, 26, 33, 21, 40};
        int expected = 5;

        int actual = solution.lastStoneWeightII(stones);

        assertEquals(expected, actual);
    }
}
