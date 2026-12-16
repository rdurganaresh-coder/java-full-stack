package leetcode.strings.lc_2288_apply_discount_to_prices.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2288_ApplyDiscountToPrices_Approach1}.
 * Problem: Apply Discount to Prices - https://leetcode.com/problems/apply-discount-to-prices/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2288_ApplyDiscountToPrices_Approach1Test {

    private final Solution2288_ApplyDiscountToPrices_Approach1 solution = new Solution2288_ApplyDiscountToPrices_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  sentence = "there are $1 $2 and 5$ candies in the shop", discount = 50
        // Output: "there are $0.50 $1.00 and 5$ candies in the shop"
        String sentence = "there are $1 $2 and 5$ candies in the shop";
        int discount = 50;
        String expected = "there are $0.50 $1.00 and 5$ candies in the shop";

        String actual = solution.discountPrices(sentence, discount);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  sentence = "1 2 $3 4 $5 $6 7 8$ $9 $10$", discount = 100
        // Output: "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$"
        String sentence = "1 2 $3 4 $5 $6 7 8$ $9 $10$";
        int discount = 100;
        String expected = "1 2 $0.00 4 $0.00 $0.00 7 8$ $0.00 $10$";

        String actual = solution.discountPrices(sentence, discount);

        assertEquals(expected, actual);
    }
}
