package leetcode.dp.lc_2209_minimum_white_tiles_after_covering_with_carpets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets}.
 * Problem: Minimum White Tiles After Covering With Carpets - https://leetcode.com/problems/minimum-white-tiles-after-covering-with-carpets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2209_MinimumWhiteTilesAfterCoveringWithCarpetsTest {

    private final Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets solution = new Solution2209_MinimumWhiteTilesAfterCoveringWithCarpets();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  floor = "10110101", numCarpets = 2, carpetLen = 2
        // Output: 2
        String floor = "10110101";
        int numCarpets = 2;
        int carpetLen = 2;
        int expected = 2;

        int actual = solution.minimumWhiteTiles(floor, numCarpets, carpetLen);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  floor = "11111", numCarpets = 2, carpetLen = 3
        // Output: 0
        String floor = "11111";
        int numCarpets = 2;
        int carpetLen = 3;
        int expected = 0;

        int actual = solution.minimumWhiteTiles(floor, numCarpets, carpetLen);

        assertEquals(expected, actual);
    }
}
