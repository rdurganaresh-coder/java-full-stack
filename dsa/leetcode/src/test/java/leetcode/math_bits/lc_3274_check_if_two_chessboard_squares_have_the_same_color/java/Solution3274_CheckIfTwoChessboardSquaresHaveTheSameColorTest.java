package leetcode.math_bits.lc_3274_check_if_two_chessboard_squares_have_the_same_color.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor}.
 * Problem: Check if Two Chessboard Squares Have the Same Color - https://leetcode.com/problems/check-if-two-chessboard-squares-have-the-same-color/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColorTest {

    private final Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor solution = new Solution3274_CheckIfTwoChessboardSquaresHaveTheSameColor();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  coordinate1 = "a1", coordinate2 = "c3"
        // Output: true
        String coordinate1 = "a1";
        String coordinate2 = "c3";
        boolean expected = true;

        boolean actual = solution.checkTwoChessboards(coordinate1, coordinate2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  coordinate1 = "a1", coordinate2 = "h3"
        // Output: false
        String coordinate1 = "a1";
        String coordinate2 = "h3";
        boolean expected = false;

        boolean actual = solution.checkTwoChessboards(coordinate1, coordinate2);

        assertEquals(expected, actual);
    }
}
