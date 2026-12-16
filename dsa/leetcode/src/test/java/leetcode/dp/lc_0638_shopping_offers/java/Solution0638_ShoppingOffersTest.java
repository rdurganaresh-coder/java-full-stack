package leetcode.dp.lc_0638_shopping_offers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0638_ShoppingOffers}.
 * Problem: Shopping Offers - https://leetcode.com/problems/shopping-offers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0638_ShoppingOffersTest {

    private final Solution0638_ShoppingOffers solution = new Solution0638_ShoppingOffers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  price = [2,5], special = [[3,0,5],[1,2,10]], needs = [3,2]
        // Output: 14
        List<Integer> price = new ArrayList<>(List.of(2, 5));
        List<List<Integer>> special = new ArrayList<>(List.of(List.of(3, 0, 5), List.of(1, 2, 10)));
        List<Integer> needs = new ArrayList<>(List.of(3, 2));
        int expected = 14;

        int actual = solution.shoppingOffers(price, special, needs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  price = [2,3,4], special = [[1,1,0,4],[2,2,1,9]], needs = [1,2,1]
        // Output: 11
        List<Integer> price = new ArrayList<>(List.of(2, 3, 4));
        List<List<Integer>> special = new ArrayList<>(List.of(List.of(1, 1, 0, 4), List.of(2, 2, 1, 9)));
        List<Integer> needs = new ArrayList<>(List.of(1, 2, 1));
        int expected = 11;

        int actual = solution.shoppingOffers(price, special, needs);

        assertEquals(expected, actual);
    }
}
