package leetcode.math_bits.lc_1033_moving_stones_until_consecutive.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1033_MovingStonesUntilConsecutive}.
 * Problem: Moving Stones Until Consecutive - https://leetcode.com/problems/moving-stones-until-consecutive/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1033_MovingStonesUntilConsecutiveTest {

    private final Solution1033_MovingStonesUntilConsecutive solution = new Solution1033_MovingStonesUntilConsecutive();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = 1, b = 2, c = 5
        // Output: [1,2]
        int a = 1;
        int b = 2;
        int c = 5;
        int[] expected = new int[]{1, 2};

        int[] actual = solution.numMovesStones(a, b, c);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = 4, b = 3, c = 2
        // Output: [0,0]
        int a = 4;
        int b = 3;
        int c = 2;
        int[] expected = new int[]{0, 0};

        int[] actual = solution.numMovesStones(a, b, c);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  a = 3, b = 5, c = 1
        // Output: [1,2]
        int a = 3;
        int b = 5;
        int c = 1;
        int[] expected = new int[]{1, 2};

        int[] actual = solution.numMovesStones(a, b, c);

        assertArrayEquals(expected, actual);
    }
}
