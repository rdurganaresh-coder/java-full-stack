package leetcode.binary_search.lc_2271_maximum_white_tiles_covered_by_a_carpet.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2271_MaximumWhiteTilesCoveredByACarpet}.
 * Problem: Maximum White Tiles Covered by a Carpet - https://leetcode.com/problems/maximum-white-tiles-covered-by-a-carpet/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2271_MaximumWhiteTilesCoveredByACarpetTest {

    private final Solution2271_MaximumWhiteTilesCoveredByACarpet solution = new Solution2271_MaximumWhiteTilesCoveredByACarpet();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tiles = [[1,5],[10,11],[12,18],[20,25],[30,32]], carpetLen = 10
        // Output: 9
        int[][] tiles = new int[][]{{1, 5}, {10, 11}, {12, 18}, {20, 25}, {30, 32}};
        int carpetLen = 10;
        int expected = 9;

        int actual = solution.maximumWhiteTiles(tiles, carpetLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tiles = [[10,11],[1,1]], carpetLen = 2
        // Output: 2
        int[][] tiles = new int[][]{{10, 11}, {1, 1}};
        int carpetLen = 2;
        int expected = 2;

        int actual = solution.maximumWhiteTiles(tiles, carpetLen);

        assertEquals(expected, actual);
    }
}
