package leetcode.binary_search.lc_0367_valid_perfect_square.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0367_ValidPerfectSquare_Approach3}.
 * Problem: Valid Perfect Square - https://leetcode.com/problems/valid-perfect-square/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0367_ValidPerfectSquare_Approach3Test {

    private final Solution0367_ValidPerfectSquare_Approach3 solution = new Solution0367_ValidPerfectSquare_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 16
        // Output: true
        int num = 16;
        boolean expected = true;

        boolean actual = solution.isPerfectSquare(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 14
        // Output: false
        int num = 14;
        boolean expected = false;

        boolean actual = solution.isPerfectSquare(num);

        assertEquals(expected, actual);
    }
}
