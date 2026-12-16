package leetcode.math_bits.lc_0836_rectangle_overlap.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0836_RectangleOverlap_Approach1}.
 * Problem: Rectangle Overlap - https://leetcode.com/problems/rectangle-overlap/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0836_RectangleOverlap_Approach1Test {

    private final Solution0836_RectangleOverlap_Approach1 solution = new Solution0836_RectangleOverlap_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  rec1 = [0,0,2,2], rec2 = [1,1,3,3]
        // Output: true
        int[] rec1 = new int[]{0, 0, 2, 2};
        int[] rec2 = new int[]{1, 1, 3, 3};
        boolean expected = true;

        boolean actual = solution.isRectangleOverlap(rec1, rec2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  rec1 = [0,0,1,1], rec2 = [1,0,2,1]
        // Output: false
        int[] rec1 = new int[]{0, 0, 1, 1};
        int[] rec2 = new int[]{1, 0, 2, 1};
        boolean expected = false;

        boolean actual = solution.isRectangleOverlap(rec1, rec2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  rec1 = [0,0,1,1], rec2 = [2,2,3,3]
        // Output: false
        int[] rec1 = new int[]{0, 0, 1, 1};
        int[] rec2 = new int[]{2, 2, 3, 3};
        boolean expected = false;

        boolean actual = solution.isRectangleOverlap(rec1, rec2);

        assertEquals(expected, actual);
    }
}
