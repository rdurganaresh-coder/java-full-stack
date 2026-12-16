package leetcode.dp.lc_3250_find_the_count_of_monotonic_pairs_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3250_FindTheCountOfMonotonicPairsI}.
 * Problem: Find the Count of Monotonic Pairs I - https://leetcode.com/problems/find-the-count-of-monotonic-pairs-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3250_FindTheCountOfMonotonicPairsITest {

    private final Solution3250_FindTheCountOfMonotonicPairsI solution = new Solution3250_FindTheCountOfMonotonicPairsI();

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
