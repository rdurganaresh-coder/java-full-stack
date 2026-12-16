package leetcode.binary_search.lc_2517_maximum_tastiness_of_candy_basket.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2517_MaximumTastinessOfCandyBasket}.
 * Problem: Maximum Tastiness of Candy Basket - https://leetcode.com/problems/maximum-tastiness-of-candy-basket/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2517_MaximumTastinessOfCandyBasketTest {

    private final Solution2517_MaximumTastinessOfCandyBasket solution = new Solution2517_MaximumTastinessOfCandyBasket();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  price = [13,5,1,8,21,2], k = 3
        // Output: 8
        int[] price = new int[]{13, 5, 1, 8, 21, 2};
        int k = 3;
        int expected = 8;

        int actual = solution.maximumTastiness(price, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  price = [1,3,1], k = 2
        // Output: 2
        int[] price = new int[]{1, 3, 1};
        int k = 2;
        int expected = 2;

        int actual = solution.maximumTastiness(price, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  price = [7,7,7,7], k = 2
        // Output: 0
        int[] price = new int[]{7, 7, 7, 7};
        int k = 2;
        int expected = 0;

        int actual = solution.maximumTastiness(price, k);

        assertEquals(expected, actual);
    }
}
