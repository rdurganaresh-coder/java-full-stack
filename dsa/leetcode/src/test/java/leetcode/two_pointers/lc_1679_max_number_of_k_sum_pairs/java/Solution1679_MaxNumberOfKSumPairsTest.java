package leetcode.two_pointers.lc_1679_max_number_of_k_sum_pairs.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1679_MaxNumberOfKSumPairs}.
 * Problem: Max Number of K-Sum Pairs - https://leetcode.com/problems/max-number-of-k-sum-pairs/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1679_MaxNumberOfKSumPairsTest {

    private final Solution1679_MaxNumberOfKSumPairs solution = new Solution1679_MaxNumberOfKSumPairs();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], k = 5
        // Output: 2
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 5;
        int expected = 2;

        int actual = solution.maxOperations(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,3,4,3], k = 6
        // Output: 1
        int[] nums = new int[]{3, 1, 3, 4, 3};
        int k = 6;
        int expected = 1;

        int actual = solution.maxOperations(nums, k);

        assertEquals(expected, actual);
    }
}
