package leetcode.math_bits.lc_1716_calculate_money_in_leetcode_bank.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1716_CalculateMoneyInLeetcodeBank_Approach2}.
 * Problem: Calculate Money in Leetcode Bank - https://leetcode.com/problems/calculate-money-in-leetcode-bank/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1716_CalculateMoneyInLeetcodeBank_Approach2Test {

    private final Solution1716_CalculateMoneyInLeetcodeBank_Approach2 solution = new Solution1716_CalculateMoneyInLeetcodeBank_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: 10
        int n = 4;
        int expected = 10;

        int actual = solution.totalMoney(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 10
        // Output: 37
        int n = 10;
        int expected = 37;

        int actual = solution.totalMoney(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 20
        // Output: 96
        int n = 20;
        int expected = 96;

        int actual = solution.totalMoney(n);

        assertEquals(expected, actual);
    }
}
