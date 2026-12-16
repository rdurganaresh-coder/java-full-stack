package leetcode.binary_search.lc_2055_plates_between_candles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2055_PlatesBetweenCandles}.
 * Problem: Plates Between Candles - https://leetcode.com/problems/plates-between-candles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2055_PlatesBetweenCandlesTest {

    private final Solution2055_PlatesBetweenCandles solution = new Solution2055_PlatesBetweenCandles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "**|**|***|", queries = [[2,5],[5,9]]
        // Output: [2,3]
        String s = "**|**|***|";
        int[][] queries = new int[][]{{2, 5}, {5, 9}};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.platesBetweenCandles(s, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "***|**|*****|**||**|*", queries = [[1,17],[4,5],[14,17],[5,11],[15,16]]
        // Output: [9,0,0,0,0]
        String s = "***|**|*****|**||**|*";
        int[][] queries = new int[][]{{1, 17}, {4, 5}, {14, 17}, {5, 11}, {15, 16}};
        int[] expected = new int[]{9, 0, 0, 0, 0};

        int[] actual = solution.platesBetweenCandles(s, queries);

        assertArrayEquals(expected, actual);
    }
}
