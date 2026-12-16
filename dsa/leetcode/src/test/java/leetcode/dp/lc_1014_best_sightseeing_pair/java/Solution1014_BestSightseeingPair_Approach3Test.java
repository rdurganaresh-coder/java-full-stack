package leetcode.dp.lc_1014_best_sightseeing_pair.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1014_BestSightseeingPair_Approach3}.
 * Problem: Best Sightseeing Pair - https://leetcode.com/problems/best-sightseeing-pair/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1014_BestSightseeingPair_Approach3Test {

    private final Solution1014_BestSightseeingPair_Approach3 solution = new Solution1014_BestSightseeingPair_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  values = [8,1,5,2,6]
        // Output: 11
        int[] values = new int[]{8, 1, 5, 2, 6};
        int expected = 11;

        int actual = solution.maxScoreSightseeingPair(values);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  values = [1,2]
        // Output: 2
        int[] values = new int[]{1, 2};
        int expected = 2;

        int actual = solution.maxScoreSightseeingPair(values);

        assertEquals(expected, actual);
    }
}
