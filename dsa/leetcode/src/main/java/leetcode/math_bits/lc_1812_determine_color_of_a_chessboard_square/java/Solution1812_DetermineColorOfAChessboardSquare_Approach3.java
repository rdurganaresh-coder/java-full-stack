package leetcode.math_bits.lc_1812_determine_color_of_a_chessboard_square.java;

// Problem: Determine Color of a Chessboard Square
// Approach 3/3: 😼 O(1) 1 Liner; Beats 💯%; Java | Python | JavaScript | TypeScript | C++
// Source: https://leetcode.com/problems/determine-color-of-a-chessboard-square/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1812 - Determine Color of a Chessboard Square (Easy)
 *
 * You are given coordinates, a string that represents the coordinates of a square of the chessboard. Below
 * is a chessboard for your reference.
 *
 * Return true if the square is white, and false if the square is black.
 *
 * The coordinate will always represent a valid chessboard square. The coordinate will always have the
 * letter first, and the number second.
 *
 * Example 1:
 *
 * Input: coordinates = "a1"
 * Output: false
 * Explanation: From the chessboard above, the square with coordinates "a1" is black, so return false.
 *
 * Example 2:
 *
 * Input: coordinates = "h3"
 * Output: true
 * Explanation: From the chessboard above, the square with coordinates "h3" is white, so return true.
 *
 * Example 3:
 *
 * Input: coordinates = "c7"
 * Output: false
 *
 * Constraints:
 *
 * - coordinates.length == 2
 *
 * - 'a' <= coordinates[0] <= 'h'
 *
 * - '1' <= coordinates[1] <= '8'
 */
public class Solution1812_DetermineColorOfAChessboardSquare_Approach3 {
    public boolean squareIsWhite(String coordinates) {
        // Intuition: color depends on parity of col+row
        int col = coordinates.charAt(0) - 'a' + 1;
        int row = coordinates.charAt(1) - '0';
        return (col + row) % 2 == 1;
    }
}
