package leetcode.strings.lc_2833_furthest_point_from_origin.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2833_FurthestPointFromOrigin_Approach1}.
 * Problem: Furthest Point From Origin - https://leetcode.com/problems/furthest-point-from-origin/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2833_FurthestPointFromOrigin_Approach1Test {

    private final Solution2833_FurthestPointFromOrigin_Approach1 solution = new Solution2833_FurthestPointFromOrigin_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  moves = "L_RL__R"
        // Output: 3
        String moves = "L_RL__R";
        int expected = 3;

        int actual = solution.furthestDistanceFromOrigin(moves);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  moves = "_R__LL_"
        // Output: 5
        String moves = "_R__LL_";
        int expected = 5;

        int actual = solution.furthestDistanceFromOrigin(moves);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  moves = "_______"
        // Output: 7
        String moves = "_______";
        int expected = 7;

        int actual = solution.furthestDistanceFromOrigin(moves);

        assertEquals(expected, actual);
    }
}
