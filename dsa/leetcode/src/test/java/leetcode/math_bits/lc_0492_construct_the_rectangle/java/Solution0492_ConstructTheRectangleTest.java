package leetcode.math_bits.lc_0492_construct_the_rectangle.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0492_ConstructTheRectangle}.
 * Problem: Construct the Rectangle - https://leetcode.com/problems/construct-the-rectangle/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0492_ConstructTheRectangleTest {

    private final Solution0492_ConstructTheRectangle solution = new Solution0492_ConstructTheRectangle();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  area = 4
        // Output: [2,2]
        int area = 4;
        int[] expected = new int[]{2, 2};

        int[] actual = solution.constructRectangle(area);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  area = 37
        // Output: [37,1]
        int area = 37;
        int[] expected = new int[]{37, 1};

        int[] actual = solution.constructRectangle(area);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  area = 122122
        // Output: [427,286]
        int area = 122122;
        int[] expected = new int[]{427, 286};

        int[] actual = solution.constructRectangle(area);

        assertArrayEquals(expected, actual);
    }
}
