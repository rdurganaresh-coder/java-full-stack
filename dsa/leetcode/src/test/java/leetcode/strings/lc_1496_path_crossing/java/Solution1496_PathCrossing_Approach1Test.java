package leetcode.strings.lc_1496_path_crossing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1496_PathCrossing_Approach1}.
 * Problem: Path Crossing - https://leetcode.com/problems/path-crossing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1496_PathCrossing_Approach1Test {

    private final Solution1496_PathCrossing_Approach1 solution = new Solution1496_PathCrossing_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  path = "NES"
        // Output: false
        String path = "NES";
        boolean expected = false;

        boolean actual = solution.isPathCrossing(path);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  path = "NESWW"
        // Output: true
        String path = "NESWW";
        boolean expected = true;

        boolean actual = solution.isPathCrossing(path);

        assertEquals(expected, actual);
    }
}
