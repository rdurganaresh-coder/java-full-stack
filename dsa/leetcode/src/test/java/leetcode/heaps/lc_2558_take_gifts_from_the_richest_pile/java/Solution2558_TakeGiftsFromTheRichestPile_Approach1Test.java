package leetcode.heaps.lc_2558_take_gifts_from_the_richest_pile.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2558_TakeGiftsFromTheRichestPile_Approach1}.
 * Problem: Take Gifts From the Richest Pile - https://leetcode.com/problems/take-gifts-from-the-richest-pile/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2558_TakeGiftsFromTheRichestPile_Approach1Test {

    private final Solution2558_TakeGiftsFromTheRichestPile_Approach1 solution = new Solution2558_TakeGiftsFromTheRichestPile_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  gifts = [25,64,9,4,100], k = 4
        // Output: 29
        int[] gifts = new int[]{25, 64, 9, 4, 100};
        int k = 4;
        long expected = 29L;

        long actual = solution.pickGifts(gifts, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  gifts = [1,1,1,1], k = 4
        // Output: 4
        int[] gifts = new int[]{1, 1, 1, 1};
        int k = 4;
        long expected = 4L;

        long actual = solution.pickGifts(gifts, k);

        assertEquals(expected, actual);
    }
}
