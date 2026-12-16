package leetcode.two_pointers.lc_1040_moving_stones_until_consecutive_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1040_MovingStonesUntilConsecutiveIi_Approach1}.
 * Problem: Moving Stones Until Consecutive II - https://leetcode.com/problems/moving-stones-until-consecutive-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1040_MovingStonesUntilConsecutiveIi_Approach1Test {

    private final Solution1040_MovingStonesUntilConsecutiveIi_Approach1 solution = new Solution1040_MovingStonesUntilConsecutiveIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  stones = [7,4,9]
        // Output: [1,2]
        int[] stones = new int[]{7, 4, 9};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.numMovesStonesII(stones);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  stones = [6,5,4,3,10]
        // Output: [2,3]
        int[] stones = new int[]{6, 5, 4, 3, 10};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.numMovesStonesII(stones);

        assertArrayEquals(expected, actual);
    }
}
