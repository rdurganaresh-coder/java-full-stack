package leetcode.math_bits.lc_0462_minimum_moves_to_equal_array_elements_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2}.
 * Problem: Minimum Moves to Equal Array Elements II - https://leetcode.com/problems/minimum-moves-to-equal-array-elements-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2Test {

    private final Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2 solution = new Solution0462_MinimumMovesToEqualArrayElementsIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 2
        int[] nums = new int[]{1, 2, 3};
        int expected = 2;

        int actual = solution.minMoves2(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,2,9]
        // Output: 16
        int[] nums = new int[]{1, 10, 2, 9};
        int expected = 16;

        int actual = solution.minMoves2(nums);

        assertEquals(expected, actual);
    }
}
