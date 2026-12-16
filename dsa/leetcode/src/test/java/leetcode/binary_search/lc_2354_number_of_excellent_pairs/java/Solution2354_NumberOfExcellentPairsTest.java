package leetcode.binary_search.lc_2354_number_of_excellent_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2354_NumberOfExcellentPairs}.
 * Problem: Number of Excellent Pairs - https://leetcode.com/problems/number-of-excellent-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2354_NumberOfExcellentPairsTest {

    private final Solution2354_NumberOfExcellentPairs solution = new Solution2354_NumberOfExcellentPairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,1], k = 3
        // Output: 5
        int[] nums = new int[]{1, 2, 3, 1};
        int k = 3;
        long expected = 5L;

        long actual = solution.countExcellentPairs(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,1,1], k = 10
        // Output: 0
        int[] nums = new int[]{5, 1, 1};
        int k = 10;
        long expected = 0L;

        long actual = solution.countExcellentPairs(nums, k);

        assertEquals(expected, actual);
    }
}
