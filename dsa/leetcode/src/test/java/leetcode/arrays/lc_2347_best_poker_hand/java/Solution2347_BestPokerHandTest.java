package leetcode.arrays.lc_2347_best_poker_hand.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2347_BestPokerHand}.
 * Problem: Best Poker Hand - https://leetcode.com/problems/best-poker-hand/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2347_BestPokerHandTest {

    private final Solution2347_BestPokerHand solution = new Solution2347_BestPokerHand();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ranks = [13,2,3,1,9], suits = ["a","a","a","a","a"]
        // Output: "Flush"
        int[] ranks = new int[]{13, 2, 3, 1, 9};
        char[] suits = new char[]{'a', 'a', 'a', 'a', 'a'};
        String expected = "Flush";

        String actual = solution.bestHand(ranks, suits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ranks = [4,4,2,4,4], suits = ["d","a","a","b","c"]
        // Output: "Three of a Kind"
        int[] ranks = new int[]{4, 4, 2, 4, 4};
        char[] suits = new char[]{'d', 'a', 'a', 'b', 'c'};
        String expected = "Three of a Kind";

        String actual = solution.bestHand(ranks, suits);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  ranks = [10,10,2,12,9], suits = ["a","b","c","a","d"]
        // Output: "Pair"
        int[] ranks = new int[]{10, 10, 2, 12, 9};
        char[] suits = new char[]{'a', 'b', 'c', 'a', 'd'};
        String expected = "Pair";

        String actual = solution.bestHand(ranks, suits);

        assertEquals(expected, actual);
    }
}
