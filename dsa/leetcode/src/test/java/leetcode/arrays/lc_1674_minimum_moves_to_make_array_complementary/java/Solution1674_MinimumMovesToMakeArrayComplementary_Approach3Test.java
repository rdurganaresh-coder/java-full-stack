package leetcode.arrays.lc_1674_minimum_moves_to_make_array_complementary.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1674_MinimumMovesToMakeArrayComplementary_Approach3}.
 * Problem: Minimum Moves to Make Array Complementary - https://leetcode.com/problems/minimum-moves-to-make-array-complementary/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1674_MinimumMovesToMakeArrayComplementary_Approach3Test {

    private final Solution1674_MinimumMovesToMakeArrayComplementary_Approach3 solution = new Solution1674_MinimumMovesToMakeArrayComplementary_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,4,3], limit = 4
        // Output: 1
        int[] nums = new int[]{1, 2, 4, 3};
        int limit = 4;
        int expected = 1;

        int actual = solution.minMoves(nums, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2,1], limit = 2
        // Output: 2
        int[] nums = new int[]{1, 2, 2, 1};
        int limit = 2;
        int expected = 2;

        int actual = solution.minMoves(nums, limit);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,1,2], limit = 2
        // Output: 0
        int[] nums = new int[]{1, 2, 1, 2};
        int limit = 2;
        int expected = 0;

        int actual = solution.minMoves(nums, limit);

        assertEquals(expected, actual);
    }
}
