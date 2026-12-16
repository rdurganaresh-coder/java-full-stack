package leetcode.arrays.lc_1007_minimum_domino_rotations_for_equal_row.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1007_MinimumDominoRotationsForEqualRow_Approach1}.
 * Problem: Minimum Domino Rotations For Equal Row - https://leetcode.com/problems/minimum-domino-rotations-for-equal-row/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1007_MinimumDominoRotationsForEqualRow_Approach1Test {

    private final Solution1007_MinimumDominoRotationsForEqualRow_Approach1 solution = new Solution1007_MinimumDominoRotationsForEqualRow_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  tops = [2,1,2,4,2,2], bottoms = [5,2,6,2,3,2]
        // Output: 2
        int[] tops = new int[]{2, 1, 2, 4, 2, 2};
        int[] bottoms = new int[]{5, 2, 6, 2, 3, 2};
        int expected = 2;

        int actual = solution.minDominoRotations(tops, bottoms);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  tops = [3,5,1,2,3], bottoms = [3,6,3,3,4]
        // Output: -1
        int[] tops = new int[]{3, 5, 1, 2, 3};
        int[] bottoms = new int[]{3, 6, 3, 3, 4};
        int expected = -1;

        int actual = solution.minDominoRotations(tops, bottoms);

        assertEquals(expected, actual);
    }
}
