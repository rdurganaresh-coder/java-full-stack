package leetcode.strings.lc_2391_minimum_amount_of_time_to_collect_garbage.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2}.
 * Problem: Minimum Amount of Time to Collect Garbage - https://leetcode.com/problems/minimum-amount-of-time-to-collect-garbage/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2Test {

    private final Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2 solution = new Solution2391_MinimumAmountOfTimeToCollectGarbage_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  garbage = ["G","P","GP","GG"], travel = [2,4,3]
        // Output: 21
        String[] garbage = new String[]{"G", "P", "GP", "GG"};
        int[] travel = new int[]{2, 4, 3};
        int expected = 21;

        int actual = solution.garbageCollection(garbage, travel);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  garbage = ["MMM","PGM","GP"], travel = [3,10]
        // Output: 37
        String[] garbage = new String[]{"MMM", "PGM", "GP"};
        int[] travel = new int[]{3, 10};
        int expected = 37;

        int actual = solution.garbageCollection(garbage, travel);

        assertEquals(expected, actual);
    }
}
