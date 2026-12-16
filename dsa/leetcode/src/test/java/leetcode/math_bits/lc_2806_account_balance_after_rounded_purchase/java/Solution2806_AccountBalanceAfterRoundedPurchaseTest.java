package leetcode.math_bits.lc_2806_account_balance_after_rounded_purchase.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2806_AccountBalanceAfterRoundedPurchase}.
 * Problem: Account Balance After Rounded Purchase - https://leetcode.com/problems/account-balance-after-rounded-purchase/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2806_AccountBalanceAfterRoundedPurchaseTest {

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  purchaseAmount = 9
        // Output: 90
        int purchaseAmount = 9;
        int expected = 90;

        int actual = Solution2806_AccountBalanceAfterRoundedPurchase.accountBalanceAfterPurchase(purchaseAmount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  purchaseAmount = 15
        // Output: 80
        int purchaseAmount = 15;
        int expected = 80;

        int actual = Solution2806_AccountBalanceAfterRoundedPurchase.accountBalanceAfterPurchase(purchaseAmount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  purchaseAmount = 10
        // Output: 90
        int purchaseAmount = 10;
        int expected = 90;

        int actual = Solution2806_AccountBalanceAfterRoundedPurchase.accountBalanceAfterPurchase(purchaseAmount);

        assertEquals(expected, actual);
    }
}
