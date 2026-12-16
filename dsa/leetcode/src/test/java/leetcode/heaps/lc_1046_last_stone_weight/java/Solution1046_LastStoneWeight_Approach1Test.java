package leetcode.heaps.lc_1046_last_stone_weight.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1046_LastStoneWeight_Approach1}.
 * Problem: Last Stone Weight - https://leetcode.com/problems/last-stone-weight/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1046_LastStoneWeight_Approach1Test {

    private final Solution1046_LastStoneWeight_Approach1 solution = new Solution1046_LastStoneWeight_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [2,7,4,1,8,1]
        // Output: 1
        int[] stones = new int[]{2, 7, 4, 1, 8, 1};
        int expected = 1;

        int actual = solution.lastStoneWeight(stones);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [1]
        // Output: 1
        int[] stones = new int[]{1};
        int expected = 1;

        int actual = solution.lastStoneWeight(stones);

        assertEquals(expected, actual);
    }
}
