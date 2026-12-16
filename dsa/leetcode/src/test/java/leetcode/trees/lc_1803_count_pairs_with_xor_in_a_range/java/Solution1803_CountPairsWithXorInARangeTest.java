package leetcode.trees.lc_1803_count_pairs_with_xor_in_a_range.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1803_CountPairsWithXorInARange}.
 * Problem: Count Pairs With XOR in a Range - https://leetcode.com/problems/count-pairs-with-xor-in-a-range/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1803_CountPairsWithXorInARangeTest {

    private final Solution1803_CountPairsWithXorInARange solution = new Solution1803_CountPairsWithXorInARange();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,4,2,7], low = 2, high = 6
        // Output: 6
        int[] nums = new int[]{1, 4, 2, 7};
        int low = 2;
        int high = 6;
        int expected = 6;

        int actual = solution.countPairs(nums, low, high);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [9,8,4,2,1], low = 5, high = 14
        // Output: 8
        int[] nums = new int[]{9, 8, 4, 2, 1};
        int low = 5;
        int high = 14;
        int expected = 8;

        int actual = solution.countPairs(nums, low, high);

        assertEquals(expected, actual);
    }
}
