package leetcode.binary_search.lc_0875_koko_eating_bananas.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0875_KokoEatingBananas_Approach3}.
 * Problem: Koko Eating Bananas - https://leetcode.com/problems/koko-eating-bananas/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0875_KokoEatingBananas_Approach3Test {

    private final Solution0875_KokoEatingBananas_Approach3 solution = new Solution0875_KokoEatingBananas_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  piles = [3,6,7,11], h = 8
        // Output: 4
        int[] piles = new int[]{3, 6, 7, 11};
        int h = 8;
        int expected = 4;

        int actual = solution.minEatingSpeed(piles, h);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  piles = [30,11,23,4,20], h = 5
        // Output: 30
        int[] piles = new int[]{30, 11, 23, 4, 20};
        int h = 5;
        int expected = 30;

        int actual = solution.minEatingSpeed(piles, h);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  piles = [30,11,23,4,20], h = 6
        // Output: 23
        int[] piles = new int[]{30, 11, 23, 4, 20};
        int h = 6;
        int expected = 23;

        int actual = solution.minEatingSpeed(piles, h);

        assertEquals(expected, actual);
    }
}
