package leetcode.dp.lc_1262_greatest_sum_divisible_by_three.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1262_GreatestSumDivisibleByThree_Approach1}.
 * Problem: Greatest Sum Divisible by Three - https://leetcode.com/problems/greatest-sum-divisible-by-three/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1262_GreatestSumDivisibleByThree_Approach1Test {

    private final Solution1262_GreatestSumDivisibleByThree_Approach1 solution = new Solution1262_GreatestSumDivisibleByThree_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,6,5,1,8]
        // Output: 18
        int[] nums = new int[]{3, 6, 5, 1, 8};
        int expected = 18;

        int actual = solution.maxSumDivThree(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4]
        // Output: 0
        int[] nums = new int[]{4};
        int expected = 0;

        int actual = solution.maxSumDivThree(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3,4,4]
        // Output: 12
        int[] nums = new int[]{1, 2, 3, 4, 4};
        int expected = 12;

        int actual = solution.maxSumDivThree(nums);

        assertEquals(expected, actual);
    }
}
