package leetcode.dp.lc_3351_sum_of_good_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3351_SumOfGoodSubsequences}.
 * Problem: Sum of Good Subsequences - https://leetcode.com/problems/sum-of-good-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3351_SumOfGoodSubsequencesTest {

    private final Solution3351_SumOfGoodSubsequences solution = new Solution3351_SumOfGoodSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1]
        // Output: 14
        int[] nums = new int[]{1, 2, 1};
        int expected = 14;

        int actual = solution.sumOfGoodSubsequences(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,5]
        // Output: 40
        int[] nums = new int[]{3, 4, 5};
        int expected = 40;

        int actual = solution.sumOfGoodSubsequences(nums);

        assertEquals(expected, actual);
    }
}
