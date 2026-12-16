package leetcode.dp.lc_2218_maximum_value_of_k_coins_from_piles.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2218_MaximumValueOfKCoinsFromPiles}.
 * Problem: Maximum Value of K Coins From Piles - https://leetcode.com/problems/maximum-value-of-k-coins-from-piles/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2218_MaximumValueOfKCoinsFromPilesTest {

    private final Solution2218_MaximumValueOfKCoinsFromPiles solution = new Solution2218_MaximumValueOfKCoinsFromPiles();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [[1,100,3],[7,8,9]], k = 2
        // Output: 101
        List<List<Integer>> piles = new ArrayList<>(List.of(List.of(1, 100, 3), List.of(7, 8, 9)));
        int k = 2;
        int expected = 101;

        int actual = solution.maxValueOfCoins(piles, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [[100],[100],[100],[100],[100],[100],[1,1,1,1,1,1,700]], k = 7
        // Output: 706
        List<List<Integer>> piles = new ArrayList<>(List.of(List.of(100), List.of(100), List.of(100), List.of(100), List.of(100), List.of(100), List.of(1, 1, 1, 1, 1, 1, 700)));
        int k = 7;
        int expected = 706;

        int actual = solution.maxValueOfCoins(piles, k);

        assertEquals(expected, actual);
    }
}
