package leetcode.math_bits.lc_1812_determine_color_of_a_chessboard_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1812_DetermineColorOfAChessboardSquare_Approach3}.
 * Problem: Determine Color of a Chessboard Square - https://leetcode.com/problems/determine-color-of-a-chessboard-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1812_DetermineColorOfAChessboardSquare_Approach3Test {

    private final Solution1812_DetermineColorOfAChessboardSquare_Approach3 solution = new Solution1812_DetermineColorOfAChessboardSquare_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coordinates = "a1"
        // Output: false
        String coordinates = "a1";
        boolean expected = false;

        boolean actual = solution.squareIsWhite(coordinates);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coordinates = "h3"
        // Output: true
        String coordinates = "h3";
        boolean expected = true;

        boolean actual = solution.squareIsWhite(coordinates);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  coordinates = "c7"
        // Output: false
        String coordinates = "c7";
        boolean expected = false;

        boolean actual = solution.squareIsWhite(coordinates);

        assertEquals(expected, actual);
    }
}
