package leetcode.math_bits.lc_2183_count_array_pairs_divisible_by_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2183_CountArrayPairsDivisibleByK}.
 * Problem: Count Array Pairs Divisible by K - https://leetcode.com/problems/count-array-pairs-divisible-by-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2183_CountArrayPairsDivisibleByKTest {

    private final Solution2183_CountArrayPairsDivisibleByK solution = new Solution2183_CountArrayPairsDivisibleByK();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], k = 2
        // Output: 7
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 2;
        long expected = 7L;

        long actual = solution.countPairs(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], k = 5
        // Output: 0
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 5;
        long expected = 0L;

        long actual = solution.countPairs(nums, k);

        assertEquals(expected, actual);
    }
}
