package leetcode.arrays.lc_0495_teemo_attacking.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0495_TeemoAttacking_Approach1}.
 * Problem: Teemo Attacking - https://leetcode.com/problems/teemo-attacking/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0495_TeemoAttacking_Approach1Test {

    private final Solution0495_TeemoAttacking_Approach1 solution = new Solution0495_TeemoAttacking_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  timeSeries = [1,4], duration = 2
        // Output: 4
        int[] timeSeries = new int[]{1, 4};
        int duration = 2;
        int expected = 4;

        int actual = solution.findPoisonedDuration(timeSeries, duration);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  timeSeries = [1,2], duration = 2
        // Output: 3
        int[] timeSeries = new int[]{1, 2};
        int duration = 2;
        int expected = 3;

        int actual = solution.findPoisonedDuration(timeSeries, duration);

        assertEquals(expected, actual);
    }
}
