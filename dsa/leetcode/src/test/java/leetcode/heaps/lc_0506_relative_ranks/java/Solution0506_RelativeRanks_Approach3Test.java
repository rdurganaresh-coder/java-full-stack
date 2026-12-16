package leetcode.heaps.lc_0506_relative_ranks.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0506_RelativeRanks_Approach3}.
 * Problem: Relative Ranks - https://leetcode.com/problems/relative-ranks/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0506_RelativeRanks_Approach3Test {

    private final Solution0506_RelativeRanks_Approach3 solution = new Solution0506_RelativeRanks_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  score = [5,4,3,2,1]
        // Output: ["Gold Medal","Silver Medal","Bronze Medal","4","5"]
        int[] score = new int[]{5, 4, 3, 2, 1};
        String[] expected = new String[]{"Gold Medal", "Silver Medal", "Bronze Medal", "4", "5"};

        String[] actual = solution.findRelativeRanks(score);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  score = [10,3,8,9,4]
        // Output: ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
        int[] score = new int[]{10, 3, 8, 9, 4};
        String[] expected = new String[]{"Gold Medal", "5", "Bronze Medal", "Silver Medal", "4"};

        String[] actual = solution.findRelativeRanks(score);

        assertArrayEquals(expected, actual);
    }
}
