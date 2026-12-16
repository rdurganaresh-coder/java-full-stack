package leetcode.math_bits.lc_0869_reordered_power_of_2.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0869_ReorderedPowerOf2_Approach1}.
 * Problem: Reordered Power of 2 - https://leetcode.com/problems/reordered-power-of-2/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution0869_ReorderedPowerOf2_Approach1Test {

    private final Solution0869_ReorderedPowerOf2_Approach1 solution = new Solution0869_ReorderedPowerOf2_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: true
        int n = 1;
        boolean expected = true;

        boolean actual = solution.reorderedPowerOf2(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: false
        int n = 10;
        boolean expected = false;

        boolean actual = solution.reorderedPowerOf2(n);

        assertEquals(expected, actual);
    }
}
