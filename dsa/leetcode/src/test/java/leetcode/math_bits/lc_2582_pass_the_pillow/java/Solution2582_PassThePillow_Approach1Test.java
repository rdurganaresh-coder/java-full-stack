package leetcode.math_bits.lc_2582_pass_the_pillow.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2582_PassThePillow_Approach1}.
 * Problem: Pass the Pillow - https://leetcode.com/problems/pass-the-pillow/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2582_PassThePillow_Approach1Test {

    private final Solution2582_PassThePillow_Approach1 solution = new Solution2582_PassThePillow_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, time = 5
        // Output: 2
        int n = 4;
        int time = 5;
        int expected = 2;

        int actual = solution.passThePillow(n, time);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, time = 2
        // Output: 3
        int n = 3;
        int time = 2;
        int expected = 3;

        int actual = solution.passThePillow(n, time);

        assertEquals(expected, actual);
    }
}
