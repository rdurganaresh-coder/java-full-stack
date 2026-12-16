package leetcode.arrays.lc_2078_two_furthest_houses_with_different_colors.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2078_TwoFurthestHousesWithDifferentColors_Approach2}.
 * Problem: Two Furthest Houses With Different Colors - https://leetcode.com/problems/two-furthest-houses-with-different-colors/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2078_TwoFurthestHousesWithDifferentColors_Approach2Test {

    private final Solution2078_TwoFurthestHousesWithDifferentColors_Approach2 solution = new Solution2078_TwoFurthestHousesWithDifferentColors_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  colors = [1,1,1,6,1,1,1]
        // Output: 3
        int[] colors = new int[]{1, 1, 1, 6, 1, 1, 1};
        int expected = 3;

        int actual = solution.maxDistance(colors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  colors = [1,8,3,8,3]
        // Output: 4
        int[] colors = new int[]{1, 8, 3, 8, 3};
        int expected = 4;

        int actual = solution.maxDistance(colors);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  colors = [0,1]
        // Output: 1
        int[] colors = new int[]{0, 1};
        int expected = 1;

        int actual = solution.maxDistance(colors);

        assertEquals(expected, actual);
    }
}
