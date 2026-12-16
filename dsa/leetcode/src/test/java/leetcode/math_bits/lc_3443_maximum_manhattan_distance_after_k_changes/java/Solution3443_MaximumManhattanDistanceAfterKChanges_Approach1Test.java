package leetcode.math_bits.lc_3443_maximum_manhattan_distance_after_k_changes.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1}.
 * Problem: Maximum Manhattan Distance After K Changes - https://leetcode.com/problems/maximum-manhattan-distance-after-k-changes/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1Test {

    private final Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1 solution = new Solution3443_MaximumManhattanDistanceAfterKChanges_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "NWSE", k = 1
        // Output: 3
        String s = "NWSE";
        int k = 1;
        int expected = 3;

        int actual = solution.maxDistance(s, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "NSWWEW", k = 3
        // Output: 6
        String s = "NSWWEW";
        int k = 3;
        int expected = 6;

        int actual = solution.maxDistance(s, k);

        assertEquals(expected, actual);
    }
}
