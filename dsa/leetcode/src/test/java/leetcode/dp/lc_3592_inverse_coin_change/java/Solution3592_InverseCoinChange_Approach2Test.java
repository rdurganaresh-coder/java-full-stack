package leetcode.dp.lc_3592_inverse_coin_change.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3592_InverseCoinChange_Approach2}.
 * Problem: Inverse Coin Change - https://leetcode.com/problems/inverse-coin-change/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3592_InverseCoinChange_Approach2Test {

    private final Solution3592_InverseCoinChange_Approach2 solution = new Solution3592_InverseCoinChange_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  numWays = [0,1,0,2,0,3,0,4,0,5]
        // Output: [2,4,6]
        int[] numWays = new int[]{0, 1, 0, 2, 0, 3, 0, 4, 0, 5};
        List<Integer> expected = List.of(2, 4, 6);

        List<Integer> actual = solution.findCoins(numWays);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  numWays = [1,2,2,3,4]
        // Output: [1,2,5]
        int[] numWays = new int[]{1, 2, 2, 3, 4};
        List<Integer> expected = List.of(1, 2, 5);

        List<Integer> actual = solution.findCoins(numWays);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  numWays = [1,2,3,4,15]
        // Output: []
        int[] numWays = new int[]{1, 2, 3, 4, 15};
        List<Integer> expected = List.of();

        List<Integer> actual = solution.findCoins(numWays);

        assertEquals(expected, actual);
    }
}
