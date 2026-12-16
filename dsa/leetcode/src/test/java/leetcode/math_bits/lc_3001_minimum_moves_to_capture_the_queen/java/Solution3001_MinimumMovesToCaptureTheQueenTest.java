package leetcode.math_bits.lc_3001_minimum_moves_to_capture_the_queen.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3001_MinimumMovesToCaptureTheQueen}.
 * Problem: Minimum Moves to Capture The Queen - https://leetcode.com/problems/minimum-moves-to-capture-the-queen/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3001_MinimumMovesToCaptureTheQueenTest {

    private final Solution3001_MinimumMovesToCaptureTheQueen solution = new Solution3001_MinimumMovesToCaptureTheQueen();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 1, b = 1, c = 8, d = 8, e = 2, f = 3
        // Output: 2
        int a = 1;
        int b = 1;
        int c = 8;
        int d = 8;
        int e = 2;
        int f = 3;
        int expected = 2;

        int actual = solution.minMovesToCaptureTheQueen(a, b, c, d, e, f);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 5, b = 3, c = 3, d = 4, e = 5, f = 2
        // Output: 1
        int a = 5;
        int b = 3;
        int c = 3;
        int d = 4;
        int e = 5;
        int f = 2;
        int expected = 1;

        int actual = solution.minMovesToCaptureTheQueen(a, b, c, d, e, f);

        assertEquals(expected, actual);
    }
}
