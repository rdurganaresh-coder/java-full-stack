package leetcode.dp.lc_0600_non_negative_integers_without_consecutive_ones.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3}.
 * Problem: Non-negative Integers without Consecutive Ones - https://leetcode.com/problems/non-negative-integers-without-consecutive-ones/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3Test {

    private final Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3 solution = new Solution0600_NonNegativeIntegersWithoutConsecutiveOnes_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5
        // Output: 5
        int num = 5;
        int expected = 5;

        int actual = solution.findIntegers(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: 2
        int num = 1;
        int expected = 2;

        int actual = solution.findIntegers(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 2
        // Output: 3
        int num = 2;
        int expected = 3;

        int actual = solution.findIntegers(num);

        assertEquals(expected, actual);
    }
}
