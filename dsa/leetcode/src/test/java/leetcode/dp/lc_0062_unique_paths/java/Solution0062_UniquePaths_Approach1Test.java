package leetcode.dp.lc_0062_unique_paths.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0062_UniquePaths_Approach1}.
 * Problem: Unique Paths - https://leetcode.com/problems/unique-paths/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0062_UniquePaths_Approach1Test {

    private final Solution0062_UniquePaths_Approach1 solution = new Solution0062_UniquePaths_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 3, n = 7
        // Output: 28
        int m = 3;
        int n = 7;
        int expected = 28;

        int actual = solution.uniquePaths(m, n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 3, n = 2
        // Output: 3
        int m = 3;
        int n = 2;
        int expected = 3;

        int actual = solution.uniquePaths(m, n);

        assertEquals(expected, actual);
    }
}
