package leetcode.dp.lc_2312_selling_pieces_of_wood.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2312_SellingPiecesOfWood_Approach2}.
 * Problem: Selling Pieces of Wood - https://leetcode.com/problems/selling-pieces-of-wood/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2312_SellingPiecesOfWood_Approach2Test {

    private final Solution2312_SellingPiecesOfWood_Approach2 solution = new Solution2312_SellingPiecesOfWood_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 5, prices = [[1,4,2],[2,2,7],[2,1,3]]
        // Output: 19
        int m = 3;
        int n = 5;
        int[][] prices = new int[][]{{1, 4, 2}, {2, 2, 7}, {2, 1, 3}};
        long expected = 19L;

        long actual = solution.sellingWood(m, n, prices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 4, n = 6, prices = [[3,2,10],[1,4,2],[4,1,3]]
        // Output: 32
        int m = 4;
        int n = 6;
        int[][] prices = new int[][]{{3, 2, 10}, {1, 4, 2}, {4, 1, 3}};
        long expected = 32L;

        long actual = solution.sellingWood(m, n, prices);

        assertEquals(expected, actual);
    }
}
