package leetcode.arrays.lc_0846_hand_of_straights.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0846_HandOfStraights_Approach3}.
 * Problem: Hand of Straights - https://leetcode.com/problems/hand-of-straights/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0846_HandOfStraights_Approach3Test {

    private final Solution0846_HandOfStraights_Approach3 solution = new Solution0846_HandOfStraights_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  hand = [1,2,3,6,2,3,4,7,8], groupSize = 3
        // Output: true
        int[] hand = new int[]{1, 2, 3, 6, 2, 3, 4, 7, 8};
        int groupSize = 3;
        boolean expected = true;

        boolean actual = solution.isNStraightHand(hand, groupSize);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  hand = [1,2,3,4,5], groupSize = 4
        // Output: false
        int[] hand = new int[]{1, 2, 3, 4, 5};
        int groupSize = 4;
        boolean expected = false;

        boolean actual = solution.isNStraightHand(hand, groupSize);

        assertEquals(expected, actual);
    }
}
