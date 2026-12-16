package leetcode.math_bits.lc_2761_prime_pairs_with_target_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2761_PrimePairsWithTargetSum}.
 * Problem: Prime Pairs With Target Sum - https://leetcode.com/problems/prime-pairs-with-target-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2761_PrimePairsWithTargetSumTest {

    private final Solution2761_PrimePairsWithTargetSum solution = new Solution2761_PrimePairsWithTargetSum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 10
        // Output: [[3,7],[5,5]]
        int n = 10;
        List<List<Integer>> expected = List.of(List.of(3, 7), List.of(5, 5));

        List<List<Integer>> actual = solution.findPrimePairs(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: []
        int n = 2;
        List<List<Integer>> expected = List.of();

        List<List<Integer>> actual = solution.findPrimePairs(n);

        assertEquals(expected, actual);
    }
}
