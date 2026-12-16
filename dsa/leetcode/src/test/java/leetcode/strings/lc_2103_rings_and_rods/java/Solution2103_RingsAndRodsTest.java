package leetcode.strings.lc_2103_rings_and_rods.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2103_RingsAndRods}.
 * Problem: Rings and Rods - https://leetcode.com/problems/rings-and-rods/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2103_RingsAndRodsTest {

    private final Solution2103_RingsAndRods solution = new Solution2103_RingsAndRods();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rings = "B0B6G0R6R0R6G9"
        // Output: 1
        String rings = "B0B6G0R6R0R6G9";
        int expected = 1;

        int actual = solution.countPoints(rings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rings = "B0R0G0R9R0B0G0"
        // Output: 1
        String rings = "B0R0G0R9R0B0G0";
        int expected = 1;

        int actual = solution.countPoints(rings);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rings = "G4"
        // Output: 0
        String rings = "G4";
        int expected = 0;

        int actual = solution.countPoints(rings);

        assertEquals(expected, actual);
    }
}
