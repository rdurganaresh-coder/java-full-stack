package leetcode.heaps.lc_2931_maximum_spending_after_buying_items.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2931_MaximumSpendingAfterBuyingItems}.
 * Problem: Maximum Spending After Buying Items - https://leetcode.com/problems/maximum-spending-after-buying-items/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2931_MaximumSpendingAfterBuyingItemsTest {

    private final Solution2931_MaximumSpendingAfterBuyingItems solution = new Solution2931_MaximumSpendingAfterBuyingItems();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  values = [[8,5,2],[6,4,1],[9,7,3]]
        // Output: 285
        int[][] values = new int[][]{{8, 5, 2}, {6, 4, 1}, {9, 7, 3}};
        long expected = 285L;

        long actual = solution.maxSpending(values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  values = [[10,8,6,4,2],[9,7,5,3,2]]
        // Output: 386
        int[][] values = new int[][]{{10, 8, 6, 4, 2}, {9, 7, 5, 3, 2}};
        long expected = 386L;

        long actual = solution.maxSpending(values);

        assertEquals(expected, actual);
    }
}
