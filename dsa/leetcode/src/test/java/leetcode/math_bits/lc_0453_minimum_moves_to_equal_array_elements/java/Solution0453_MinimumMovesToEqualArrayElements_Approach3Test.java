package leetcode.math_bits.lc_0453_minimum_moves_to_equal_array_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0453_MinimumMovesToEqualArrayElements_Approach3}.
 * Problem: Minimum Moves to Equal Array Elements - https://leetcode.com/problems/minimum-moves-to-equal-array-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0453_MinimumMovesToEqualArrayElements_Approach3Test {

    private final Solution0453_MinimumMovesToEqualArrayElements_Approach3 solution = new Solution0453_MinimumMovesToEqualArrayElements_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: 3
        int[] nums = new int[]{1, 2, 3};
        int expected = 3;

        int actual = solution.minMoves(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1};
        int expected = 0;

        int actual = solution.minMoves(nums);

        assertEquals(expected, actual);
    }
}
