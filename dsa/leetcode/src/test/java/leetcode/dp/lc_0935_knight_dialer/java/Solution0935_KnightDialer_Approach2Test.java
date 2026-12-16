package leetcode.dp.lc_0935_knight_dialer.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0935_KnightDialer_Approach2}.
 * Problem: Knight Dialer - https://leetcode.com/problems/knight-dialer/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0935_KnightDialer_Approach2Test {

    private final Solution0935_KnightDialer_Approach2 solution = new Solution0935_KnightDialer_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 10
        int n = 1;
        int expected = 10;

        int actual = solution.knightDialer(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 20
        int n = 2;
        int expected = 20;

        int actual = solution.knightDialer(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 3131
        // Output: 136006598
        int n = 3131;
        int expected = 136006598;

        int actual = solution.knightDialer(n);

        assertEquals(expected, actual);
    }
}
