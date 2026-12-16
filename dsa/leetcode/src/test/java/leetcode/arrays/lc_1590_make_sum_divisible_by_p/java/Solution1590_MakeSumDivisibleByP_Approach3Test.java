package leetcode.arrays.lc_1590_make_sum_divisible_by_p.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1590_MakeSumDivisibleByP_Approach3}.
 * Problem: Make Sum Divisible by P - https://leetcode.com/problems/make-sum-divisible-by-p/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1590_MakeSumDivisibleByP_Approach3Test {

    private final Solution1590_MakeSumDivisibleByP_Approach3 solution = new Solution1590_MakeSumDivisibleByP_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,4,2], p = 6
        // Output: 1
        int[] nums = new int[]{3, 1, 4, 2};
        int p = 6;
        int expected = 1;

        int actual = solution.minSubarray(nums, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [6,3,5,2], p = 9
        // Output: 2
        int[] nums = new int[]{6, 3, 5, 2};
        int p = 9;
        int expected = 2;

        int actual = solution.minSubarray(nums, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], p = 3
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        int p = 3;
        int expected = 0;

        int actual = solution.minSubarray(nums, p);

        assertEquals(expected, actual);
    }
}
