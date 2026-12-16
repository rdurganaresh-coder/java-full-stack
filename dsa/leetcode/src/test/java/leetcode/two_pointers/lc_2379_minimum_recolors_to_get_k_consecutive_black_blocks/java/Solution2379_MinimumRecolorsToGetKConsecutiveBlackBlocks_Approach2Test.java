package leetcode.two_pointers.lc_2379_minimum_recolors_to_get_k_consecutive_black_blocks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2}.
 * Problem: Minimum Recolors to Get K Consecutive Black Blocks - https://leetcode.com/problems/minimum-recolors-to-get-k-consecutive-black-blocks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2Test {

    private final Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2 solution = new Solution2379_MinimumRecolorsToGetKConsecutiveBlackBlocks_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  blocks = "WBBWWBBWBW", k = 7
        // Output: 3
        String blocks = "WBBWWBBWBW";
        int k = 7;
        int expected = 3;

        int actual = solution.minimumRecolors(blocks, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  blocks = "WBWBBBW", k = 2
        // Output: 0
        String blocks = "WBWBBBW";
        int k = 2;
        int expected = 0;

        int actual = solution.minimumRecolors(blocks, k);

        assertEquals(expected, actual);
    }
}
