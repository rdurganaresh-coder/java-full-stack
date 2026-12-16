package leetcode.arrays.lc_1403_minimum_subsequence_in_non_increasing_order.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1403_MinimumSubsequenceInNonIncreasingOrder}.
 * Problem: Minimum Subsequence in Non-Increasing Order - https://leetcode.com/problems/minimum-subsequence-in-non-increasing-order/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1403_MinimumSubsequenceInNonIncreasingOrderTest {

    private final Solution1403_MinimumSubsequenceInNonIncreasingOrder solution = new Solution1403_MinimumSubsequenceInNonIncreasingOrder();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,10,9,8]
        // Output: [10,9]
        int[] nums = new int[]{4, 3, 10, 9, 8};
        List<Integer> expected = List.of(10, 9);

        List<Integer> actual = solution.minSubsequence(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,4,7,6,7]
        // Output: [7,7,6]
        int[] nums = new int[]{4, 4, 7, 6, 7};
        List<Integer> expected = List.of(7, 7, 6);

        List<Integer> actual = solution.minSubsequence(nums);

        assertEquals(expected, actual);
    }
}
