package leetcode.matrix.lc_0959_regions_cut_by_slashes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0959_RegionsCutBySlashes_Approach1}.
 * Problem: Regions Cut By Slashes - https://leetcode.com/problems/regions-cut-by-slashes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0959_RegionsCutBySlashes_Approach1Test {

    private final Solution0959_RegionsCutBySlashes_Approach1 solution = new Solution0959_RegionsCutBySlashes_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  grid = [" /","/ "]
        // Output: 2
        String[] grid = new String[]{" /", "/ "};
        int expected = 2;

        int actual = solution.regionsBySlashes(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  grid = [" /","  "]
        // Output: 1
        String[] grid = new String[]{" /", "  "};
        int expected = 1;

        int actual = solution.regionsBySlashes(grid);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  grid = ["/\\","\\/"]
        // Output: 5
        String[] grid = new String[]{"/\\", "\\/"};
        int expected = 5;

        int actual = solution.regionsBySlashes(grid);

        assertEquals(expected, actual);
    }
}
