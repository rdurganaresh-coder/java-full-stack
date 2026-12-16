package leetcode.arrays.lc_0765_couples_holding_hands.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0765_CouplesHoldingHands_Approach1}.
 * Problem: Couples Holding Hands - https://leetcode.com/problems/couples-holding-hands/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0765_CouplesHoldingHands_Approach1Test {

    private final Solution0765_CouplesHoldingHands_Approach1 solution = new Solution0765_CouplesHoldingHands_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  row = [0,2,1,3]
        // Output: 1
        int[] row = new int[]{0, 2, 1, 3};
        int expected = 1;

        int actual = solution.minSwapsCouples(row);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  row = [3,2,0,1]
        // Output: 0
        int[] row = new int[]{3, 2, 0, 1};
        int expected = 0;

        int actual = solution.minSwapsCouples(row);

        assertEquals(expected, actual);
    }
}
