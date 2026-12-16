package leetcode.binary_search.lc_2563_count_the_number_of_fair_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2563_CountTheNumberOfFairPairs_Approach2}.
 * Problem: Count the Number of Fair Pairs - https://leetcode.com/problems/count-the-number-of-fair-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2563_CountTheNumberOfFairPairs_Approach2Test {

    private final Solution2563_CountTheNumberOfFairPairs_Approach2 solution = new Solution2563_CountTheNumberOfFairPairs_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,7,4,4,5], lower = 3, upper = 6
        // Output: 6
        int[] nums = new int[]{0, 1, 7, 4, 4, 5};
        int lower = 3;
        int upper = 6;
        long expected = 6L;

        long actual = solution.countFairPairs(nums, lower, upper);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,7,9,2,5], lower = 11, upper = 11
        // Output: 1
        int[] nums = new int[]{1, 7, 9, 2, 5};
        int lower = 11;
        int upper = 11;
        long expected = 1L;

        long actual = solution.countFairPairs(nums, lower, upper);

        assertEquals(expected, actual);
    }
}
