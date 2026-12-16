package leetcode.dp.lc_3098_find_the_sum_of_subsequence_powers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3098_FindTheSumOfSubsequencePowers}.
 * Problem: Find the Sum of Subsequence Powers - https://leetcode.com/problems/find-the-sum-of-subsequence-powers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3098_FindTheSumOfSubsequencePowersTest {

    private final Solution3098_FindTheSumOfSubsequencePowers solution = new Solution3098_FindTheSumOfSubsequencePowers();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4], k = 3
        // Output: 4
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 3;
        int expected = 4;

        int actual = solution.sumOfPowers(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2], k = 2
        // Output: 0
        int[] nums = new int[]{2, 2};
        int k = 2;
        int expected = 0;

        int actual = solution.sumOfPowers(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [4,3,-1], k = 2
        // Output: 10
        int[] nums = new int[]{4, 3, -1};
        int k = 2;
        int expected = 10;

        int actual = solution.sumOfPowers(nums, k);

        assertEquals(expected, actual);
    }
}
