package leetcode.math_bits.lc_0507_perfect_number.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0507_PerfectNumber_Approach2}.
 * Problem: Perfect Number - https://leetcode.com/problems/perfect-number/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0507_PerfectNumber_Approach2Test {

    private final Solution0507_PerfectNumber_Approach2 solution = new Solution0507_PerfectNumber_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  num = 28
        // Output: true
        int num = 28;
        boolean expected = true;

        boolean actual = solution.checkPerfectNumber(num);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  num = 7
        // Output: false
        int num = 7;
        boolean expected = false;

        boolean actual = solution.checkPerfectNumber(num);

        assertEquals(expected, actual);
    }
}
