package leetcode.dp.lc_3251_find_the_count_of_monotonic_pairs_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3251_FindTheCountOfMonotonicPairsIi_Approach1}.
 * Problem: Find the Count of Monotonic Pairs II - https://leetcode.com/problems/find-the-count-of-monotonic-pairs-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3251_FindTheCountOfMonotonicPairsIi_Approach1Test {

    private final Solution3251_FindTheCountOfMonotonicPairsIi_Approach1 solution = new Solution3251_FindTheCountOfMonotonicPairsIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,2]
        // Output: 4
        int[] nums = new int[]{2, 3, 2};
        int expected = 4;

        int actual = solution.countOfPairs(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,5,5]
        // Output: 126
        int[] nums = new int[]{5, 5, 5, 5};
        int expected = 126;

        int actual = solution.countOfPairs(nums);

        assertEquals(expected, actual);
    }
}
