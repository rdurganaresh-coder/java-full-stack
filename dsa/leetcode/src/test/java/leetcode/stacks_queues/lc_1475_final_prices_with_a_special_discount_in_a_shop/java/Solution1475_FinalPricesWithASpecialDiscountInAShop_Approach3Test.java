package leetcode.stacks_queues.lc_1475_final_prices_with_a_special_discount_in_a_shop.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3}.
 * Problem: Final Prices With a Special Discount in a Shop - https://leetcode.com/problems/final-prices-with-a-special-discount-in-a-shop/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3Test {

    private final Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3 solution = new Solution1475_FinalPricesWithASpecialDiscountInAShop_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  prices = [8,4,6,2,3]
        // Output: [4,2,4,2,3]
        int[] prices = new int[]{8, 4, 6, 2, 3};
        int[] expected = new int[]{4, 2, 4, 2, 3};

        int[] actual = solution.finalPrices(prices);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  prices = [1,2,3,4,5]
        // Output: [1,2,3,4,5]
        int[] prices = new int[]{1, 2, 3, 4, 5};
        int[] expected = new int[]{1, 2, 3, 4, 5};

        int[] actual = solution.finalPrices(prices);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  prices = [10,1,1,6]
        // Output: [9,0,1,6]
        int[] prices = new int[]{10, 1, 1, 6};
        int[] expected = new int[]{9, 0, 1, 6};

        int[] actual = solution.finalPrices(prices);

        assertArrayEquals(expected, actual);
    }
}
