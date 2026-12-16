package leetcode.binary_search.lc_2106_maximum_fruits_harvested_after_at_most_k_steps.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2}.
 * Problem: Maximum Fruits Harvested After at Most K Steps - https://leetcode.com/problems/maximum-fruits-harvested-after-at-most-k-steps/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2Test {

    private final Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2 solution = new Solution2106_MaximumFruitsHarvestedAfterAtMostKSteps_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  fruits = [[2,8],[6,3],[8,6]], startPos = 5, k = 4
        // Output: 9
        int[][] fruits = new int[][]{{2, 8}, {6, 3}, {8, 6}};
        int startPos = 5;
        int k = 4;
        int expected = 9;

        int actual = solution.maxTotalFruits(fruits, startPos, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  fruits = [[0,9],[4,1],[5,7],[6,2],[7,4],[10,9]], startPos = 5, k = 4
        // Output: 14
        int[][] fruits = new int[][]{{0, 9}, {4, 1}, {5, 7}, {6, 2}, {7, 4}, {10, 9}};
        int startPos = 5;
        int k = 4;
        int expected = 14;

        int actual = solution.maxTotalFruits(fruits, startPos, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  fruits = [[0,3],[6,4],[8,5]], startPos = 3, k = 2
        // Output: 0
        int[][] fruits = new int[][]{{0, 3}, {6, 4}, {8, 5}};
        int startPos = 3;
        int k = 2;
        int expected = 0;

        int actual = solution.maxTotalFruits(fruits, startPos, k);

        assertEquals(expected, actual);
    }
}
