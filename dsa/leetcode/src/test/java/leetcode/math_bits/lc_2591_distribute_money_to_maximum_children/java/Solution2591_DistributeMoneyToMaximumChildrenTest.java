package leetcode.math_bits.lc_2591_distribute_money_to_maximum_children.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2591_DistributeMoneyToMaximumChildren}.
 * Problem: Distribute Money to Maximum Children - https://leetcode.com/problems/distribute-money-to-maximum-children/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2591_DistributeMoneyToMaximumChildrenTest {

    private final Solution2591_DistributeMoneyToMaximumChildren solution = new Solution2591_DistributeMoneyToMaximumChildren();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  money = 20, children = 3
        // Output: 1
        int money = 20;
        int children = 3;
        int expected = 1;

        int actual = solution.distMoney(money, children);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  money = 16, children = 2
        // Output: 2
        int money = 16;
        int children = 2;
        int expected = 2;

        int actual = solution.distMoney(money, children);

        assertEquals(expected, actual);
    }
}
