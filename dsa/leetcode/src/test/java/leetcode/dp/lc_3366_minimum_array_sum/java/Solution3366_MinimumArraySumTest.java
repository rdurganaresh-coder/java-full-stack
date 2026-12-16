package leetcode.dp.lc_3366_minimum_array_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3366_MinimumArraySum}.
 * Problem: Minimum Array Sum - https://leetcode.com/problems/minimum-array-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3366_MinimumArraySumTest {

    private final Solution3366_MinimumArraySum solution = new Solution3366_MinimumArraySum();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,8,3,19,3], k = 3, op1 = 1, op2 = 1
        // Output: 23
        int[] nums = new int[]{2, 8, 3, 19, 3};
        int k = 3;
        int op1 = 1;
        int op2 = 1;
        int expected = 23;

        int actual = solution.minArraySum(nums, k, op1, op2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,3], k = 3, op1 = 2, op2 = 1
        // Output: 3
        int[] nums = new int[]{2, 4, 3};
        int k = 3;
        int op1 = 2;
        int op2 = 1;
        int expected = 3;

        int actual = solution.minArraySum(nums, k, op1, op2);

        assertEquals(expected, actual);
    }
}
