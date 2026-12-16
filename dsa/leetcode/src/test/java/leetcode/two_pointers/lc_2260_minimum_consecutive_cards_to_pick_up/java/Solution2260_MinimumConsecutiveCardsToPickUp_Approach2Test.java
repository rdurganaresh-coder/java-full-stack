package leetcode.two_pointers.lc_2260_minimum_consecutive_cards_to_pick_up.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2260_MinimumConsecutiveCardsToPickUp_Approach2}.
 * Problem: Minimum Consecutive Cards to Pick Up - https://leetcode.com/problems/minimum-consecutive-cards-to-pick-up/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2260_MinimumConsecutiveCardsToPickUp_Approach2Test {

    private final Solution2260_MinimumConsecutiveCardsToPickUp_Approach2 solution = new Solution2260_MinimumConsecutiveCardsToPickUp_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  cards = [3,4,2,3,4,7]
        // Output: 4
        int[] cards = new int[]{3, 4, 2, 3, 4, 7};
        int expected = 4;

        int actual = solution.minimumCardPickup(cards);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  cards = [1,0,5,3]
        // Output: -1
        int[] cards = new int[]{1, 0, 5, 3};
        int expected = -1;

        int actual = solution.minimumCardPickup(cards);

        assertEquals(expected, actual);
    }
}
