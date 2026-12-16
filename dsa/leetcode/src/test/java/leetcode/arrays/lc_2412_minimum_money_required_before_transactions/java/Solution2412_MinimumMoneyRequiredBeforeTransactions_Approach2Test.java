package leetcode.arrays.lc_2412_minimum_money_required_before_transactions.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2}.
 * Problem: Minimum Money Required Before Transactions - https://leetcode.com/problems/minimum-money-required-before-transactions/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts answers in any order - those assertions ignore top-level ordering.
 */
class Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2Test {

    private final Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2 solution = new Solution2412_MinimumMoneyRequiredBeforeTransactions_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  transactions = [[2,1],[5,0],[4,2]]
        // Output: 10
        int[][] transactions = new int[][]{{2, 1}, {5, 0}, {4, 2}};
        long expected = 10L;

        long actual = solution.minimumMoney(transactions);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  transactions = [[3,0],[0,3]]
        // Output: 3
        int[][] transactions = new int[][]{{3, 0}, {0, 3}};
        long expected = 3L;

        long actual = solution.minimumMoney(transactions);

        assertEquals(expected, actual);
    }
}
