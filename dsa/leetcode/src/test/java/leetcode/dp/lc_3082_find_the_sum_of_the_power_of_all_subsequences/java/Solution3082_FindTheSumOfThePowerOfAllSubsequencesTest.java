package leetcode.dp.lc_3082_find_the_sum_of_the_power_of_all_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3082_FindTheSumOfThePowerOfAllSubsequences}.
 * Problem: Find the Sum of the Power of All Subsequences - https://leetcode.com/problems/find-the-sum-of-the-power-of-all-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3082_FindTheSumOfThePowerOfAllSubsequencesTest {

    private final Solution3082_FindTheSumOfThePowerOfAllSubsequences solution = new Solution3082_FindTheSumOfThePowerOfAllSubsequences();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3], k = 3
        // Output: 6
        int[] nums = new int[]{1, 2, 3};
        int k = 3;
        int expected = 6;

        int actual = solution.sumOfPower(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3,3], k = 5
        // Output: 4
        int[] nums = new int[]{2, 3, 3};
        int k = 5;
        int expected = 4;

        int actual = solution.sumOfPower(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], k = 7
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int k = 7;
        int expected = 0;

        int actual = solution.sumOfPower(nums, k);

        assertEquals(expected, actual);
    }
}
