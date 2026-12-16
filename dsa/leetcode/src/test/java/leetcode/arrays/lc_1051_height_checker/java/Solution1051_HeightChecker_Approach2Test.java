package leetcode.arrays.lc_1051_height_checker.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1051_HeightChecker_Approach2}.
 * Problem: Height Checker - https://leetcode.com/problems/height-checker/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1051_HeightChecker_Approach2Test {

    private final Solution1051_HeightChecker_Approach2 solution = new Solution1051_HeightChecker_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  heights = [1,1,4,2,1,3]
        // Output: 3
        int[] heights = new int[]{1, 1, 4, 2, 1, 3};
        int expected = 3;

        int actual = solution.heightChecker(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  heights = [5,1,2,3,4]
        // Output: 5
        int[] heights = new int[]{5, 1, 2, 3, 4};
        int expected = 5;

        int actual = solution.heightChecker(heights);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  heights = [1,2,3,4,5]
        // Output: 0
        int[] heights = new int[]{1, 2, 3, 4, 5};
        int expected = 0;

        int actual = solution.heightChecker(heights);

        assertEquals(expected, actual);
    }
}
