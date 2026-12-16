package leetcode.math_bits.lc_1561_maximum_number_of_coins_you_can_get.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1}.
 * Problem: Maximum Number of Coins You Can Get - https://leetcode.com/problems/maximum-number-of-coins-you-can-get/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1Test {

    private final Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1 solution = new Solution1561_MaximumNumberOfCoinsYouCanGet_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [2,4,1,2,7,8]
        // Output: 9
        int[] piles = new int[]{2, 4, 1, 2, 7, 8};
        int expected = 9;

        int actual = solution.maxCoins(piles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [2,4,5]
        // Output: 4
        int[] piles = new int[]{2, 4, 5};
        int expected = 4;

        int actual = solution.maxCoins(piles);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  piles = [9,8,7,6,5,1,2,3,4]
        // Output: 18
        int[] piles = new int[]{9, 8, 7, 6, 5, 1, 2, 3, 4};
        int expected = 18;

        int actual = solution.maxCoins(piles);

        assertEquals(expected, actual);
    }
}
