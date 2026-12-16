package leetcode.arrays.lc_1465_maximum_area_of_a_piece_of_cake_after_horizontal_and_vertical.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts}.
 * Problem: Maximum Area of a Piece of Cake After Horizontal and Vertical Cuts - https://leetcode.com/problems/maximum-area-of-a-piece-of-cake-after-horizontal-and-vertical-cuts/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCutsTest {

    private final Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts solution = new Solution1465_MaximumAreaOfAPieceOfCakeAfterHorizontalAndVerticalCuts();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  h = 5, w = 4, horizontalCuts = [1,2,4], verticalCuts = [1,3]
        // Output: 4
        int h = 5;
        int w = 4;
        int[] horizontalCuts = new int[]{1, 2, 4};
        int[] verticalCuts = new int[]{1, 3};
        int expected = 4;

        int actual = solution.maxArea(h, w, horizontalCuts, verticalCuts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  h = 5, w = 4, horizontalCuts = [3,1], verticalCuts = [1]
        // Output: 6
        int h = 5;
        int w = 4;
        int[] horizontalCuts = new int[]{3, 1};
        int[] verticalCuts = new int[]{1};
        int expected = 6;

        int actual = solution.maxArea(h, w, horizontalCuts, verticalCuts);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  h = 5, w = 4, horizontalCuts = [3], verticalCuts = [3]
        // Output: 9
        int h = 5;
        int w = 4;
        int[] horizontalCuts = new int[]{3};
        int[] verticalCuts = new int[]{3};
        int expected = 9;

        int actual = solution.maxArea(h, w, horizontalCuts, verticalCuts);

        assertEquals(expected, actual);
    }
}
