package leetcode.trees.lc_3569_maximize_count_of_distinct_primes_after_split.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3}.
 * Problem: Maximize Count of Distinct Primes After Split - https://leetcode.com/problems/maximize-count-of-distinct-primes-after-split/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3Test {

    private final Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3 solution = new Solution3569_MaximizeCountOfDistinctPrimesAfterSplit_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,1,3,1,2], queries = [[1,2],[3,3]]
        // Output: [3,4]
        int[] nums = new int[]{2, 1, 3, 1, 2};
        int[][] queries = new int[][]{{1, 2}, {3, 3}};
        int[] expected = new int[]{3, 4};

        int[] actual = solution.maximumCount(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,4], queries = [[0,1]]
        // Output: [0]
        int[] nums = new int[]{2, 1, 4};
        int[][] queries = new int[][]{{0, 1}};
        int[] expected = new int[]{0};

        int[] actual = solution.maximumCount(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
