package leetcode.dp.lc_1105_filling_bookcase_shelves.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1105_FillingBookcaseShelves_Approach3}.
 * Problem: Filling Bookcase Shelves - https://leetcode.com/problems/filling-bookcase-shelves/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1105_FillingBookcaseShelves_Approach3Test {

    private final Solution1105_FillingBookcaseShelves_Approach3 solution = new Solution1105_FillingBookcaseShelves_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  books = [[1,1],[2,3],[2,3],[1,1],[1,1],[1,1],[1,2]], shelfWidth = 4
        // Output: 6
        int[][] books = new int[][]{{1, 1}, {2, 3}, {2, 3}, {1, 1}, {1, 1}, {1, 1}, {1, 2}};
        int shelfWidth = 4;
        int expected = 6;

        int actual = solution.minHeightShelves(books, shelfWidth);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  books = [[1,3],[2,4],[3,2]], shelfWidth = 6
        // Output: 4
        int[][] books = new int[][]{{1, 3}, {2, 4}, {3, 2}};
        int shelfWidth = 6;
        int expected = 4;

        int actual = solution.minHeightShelves(books, shelfWidth);

        assertEquals(expected, actual);
    }
}
