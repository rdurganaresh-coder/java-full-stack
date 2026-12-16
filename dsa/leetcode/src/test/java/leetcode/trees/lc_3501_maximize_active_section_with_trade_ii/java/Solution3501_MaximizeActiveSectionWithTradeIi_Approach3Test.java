package leetcode.trees.lc_3501_maximize_active_section_with_trade_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3501_MaximizeActiveSectionWithTradeIi_Approach3}.
 * Problem: Maximize Active Section with Trade II - https://leetcode.com/problems/maximize-active-section-with-trade-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3501_MaximizeActiveSectionWithTradeIi_Approach3Test {

    private final Solution3501_MaximizeActiveSectionWithTradeIi_Approach3 solution = new Solution3501_MaximizeActiveSectionWithTradeIi_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "01", queries = [[0,1]]
        // Output: [1]
        String s = "01";
        int[][] queries = new int[][]{{0, 1}};
        List<Integer> expected = List.of(1);

        List<Integer> actual = solution.maxActiveSectionsAfterTrade(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0100", queries = [[0,3],[0,2],[1,3],[2,3]]
        // Output: [4,3,1,1]
        String s = "0100";
        int[][] queries = new int[][]{{0, 3}, {0, 2}, {1, 3}, {2, 3}};
        List<Integer> expected = List.of(4, 3, 1, 1);

        List<Integer> actual = solution.maxActiveSectionsAfterTrade(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1000100", queries = [[1,5],[0,6],[0,4]]
        // Output: [6,7,2]
        String s = "1000100";
        int[][] queries = new int[][]{{1, 5}, {0, 6}, {0, 4}};
        List<Integer> expected = List.of(6, 7, 2);

        List<Integer> actual = solution.maxActiveSectionsAfterTrade(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 4")
    void example4() {
        // Input:  s = "01010", queries = [[0,3],[1,4],[1,3]]
        // Output: [4,4,2]
        String s = "01010";
        int[][] queries = new int[][]{{0, 3}, {1, 4}, {1, 3}};
        List<Integer> expected = List.of(4, 4, 2);

        List<Integer> actual = solution.maxActiveSectionsAfterTrade(s, queries);

        assertEquals(expected, actual);
    }
}
