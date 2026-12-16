package leetcode.math_bits.lc_0914_x_of_a_kind_in_a_deck_of_cards.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0914_XOfAKindInADeckOfCards_Approach3}.
 * Problem: X of a Kind in a Deck of Cards - https://leetcode.com/problems/x-of-a-kind-in-a-deck-of-cards/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0914_XOfAKindInADeckOfCards_Approach3Test {

    private final Solution0914_XOfAKindInADeckOfCards_Approach3 solution = new Solution0914_XOfAKindInADeckOfCards_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  deck = [1,2,3,4,4,3,2,1]
        // Output: true
        int[] deck = new int[]{1, 2, 3, 4, 4, 3, 2, 1};
        boolean expected = true;

        boolean actual = solution.hasGroupsSizeX(deck);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  deck = [1,1,1,2,2,2,3,3]
        // Output: false
        int[] deck = new int[]{1, 1, 1, 2, 2, 2, 3, 3};
        boolean expected = false;

        boolean actual = solution.hasGroupsSizeX(deck);

        assertEquals(expected, actual);
    }
}
