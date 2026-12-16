package leetcode.math_bits.lc_3178_find_the_child_who_has_the_ball_after_k_seconds.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3178_FindTheChildWhoHasTheBallAfterKSeconds}.
 * Problem: Find the Child Who Has the Ball After K Seconds - https://leetcode.com/problems/find-the-child-who-has-the-ball-after-k-seconds/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3178_FindTheChildWhoHasTheBallAfterKSecondsTest {

    private final Solution3178_FindTheChildWhoHasTheBallAfterKSeconds solution = new Solution3178_FindTheChildWhoHasTheBallAfterKSeconds();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, k = 5
        // Output: 1
        int n = 3;
        int k = 5;
        int expected = 1;

        int actual = solution.numberOfChild(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 5, k = 6
        // Output: 2
        int n = 5;
        int k = 6;
        int expected = 2;

        int actual = solution.numberOfChild(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, k = 2
        // Output: 2
        int n = 4;
        int k = 2;
        int expected = 2;

        int actual = solution.numberOfChild(n, k);

        assertEquals(expected, actual);
    }
}
