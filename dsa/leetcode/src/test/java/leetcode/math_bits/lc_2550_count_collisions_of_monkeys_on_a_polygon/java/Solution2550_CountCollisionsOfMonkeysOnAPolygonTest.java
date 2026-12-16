package leetcode.math_bits.lc_2550_count_collisions_of_monkeys_on_a_polygon.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2550_CountCollisionsOfMonkeysOnAPolygon}.
 * Problem: Count Collisions of Monkeys on a Polygon - https://leetcode.com/problems/count-collisions-of-monkeys-on-a-polygon/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2550_CountCollisionsOfMonkeysOnAPolygonTest {

    private final Solution2550_CountCollisionsOfMonkeysOnAPolygon solution = new Solution2550_CountCollisionsOfMonkeysOnAPolygon();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3
        // Output: 6
        int n = 3;
        int expected = 6;

        int actual = solution.monkeyMove(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 4
        // Output: 14
        int n = 4;
        int expected = 14;

        int actual = solution.monkeyMove(n);

        assertEquals(expected, actual);
    }
}
