package leetcode.math_bits.lc_1232_check_if_it_is_a_straight_line.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1232_CheckIfItIsAStraightLine}.
 * Problem: Check If It Is a Straight Line - https://leetcode.com/problems/check-if-it-is-a-straight-line/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1232_CheckIfItIsAStraightLineTest {

    private final Solution1232_CheckIfItIsAStraightLine solution = new Solution1232_CheckIfItIsAStraightLine();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coordinates = [[1,2],[2,3],[3,4],[4,5],[5,6],[6,7]]
        // Output: true
        int[][] coordinates = new int[][]{{1, 2}, {2, 3}, {3, 4}, {4, 5}, {5, 6}, {6, 7}};
        boolean expected = true;

        boolean actual = solution.checkStraightLine(coordinates);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coordinates = [[1,1],[2,2],[3,4],[4,5],[5,6],[7,7]]
        // Output: false
        int[][] coordinates = new int[][]{{1, 1}, {2, 2}, {3, 4}, {4, 5}, {5, 6}, {7, 7}};
        boolean expected = false;

        boolean actual = solution.checkStraightLine(coordinates);

        assertEquals(expected, actual);
    }
}
