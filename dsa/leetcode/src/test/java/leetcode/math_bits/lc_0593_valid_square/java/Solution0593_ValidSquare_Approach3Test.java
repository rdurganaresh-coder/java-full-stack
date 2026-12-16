package leetcode.math_bits.lc_0593_valid_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0593_ValidSquare_Approach3}.
 * Problem: Valid Square - https://leetcode.com/problems/valid-square/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0593_ValidSquare_Approach3Test {

    private final Solution0593_ValidSquare_Approach3 solution = new Solution0593_ValidSquare_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,1]
        // Output: true
        int[] p1 = new int[]{0, 0};
        int[] p2 = new int[]{1, 1};
        int[] p3 = new int[]{1, 0};
        int[] p4 = new int[]{0, 1};
        boolean expected = true;

        boolean actual = solution.validSquare(p1, p2, p3, p4);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  p1 = [0,0], p2 = [1,1], p3 = [1,0], p4 = [0,12]
        // Output: false
        int[] p1 = new int[]{0, 0};
        int[] p2 = new int[]{1, 1};
        int[] p3 = new int[]{1, 0};
        int[] p4 = new int[]{0, 12};
        boolean expected = false;

        boolean actual = solution.validSquare(p1, p2, p3, p4);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  p1 = [1,0], p2 = [-1,0], p3 = [0,1], p4 = [0,-1]
        // Output: true
        int[] p1 = new int[]{1, 0};
        int[] p2 = new int[]{-1, 0};
        int[] p3 = new int[]{0, 1};
        int[] p4 = new int[]{0, -1};
        boolean expected = true;

        boolean actual = solution.validSquare(p1, p2, p3, p4);

        assertEquals(expected, actual);
    }
}
