package leetcode.arrays.lc_3452_sum_of_good_numbers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3452_SumOfGoodNumbers_Approach3}.
 * Problem: Sum of Good Numbers - https://leetcode.com/problems/sum-of-good-numbers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3452_SumOfGoodNumbers_Approach3Test {

    private final Solution3452_SumOfGoodNumbers_Approach3 solution = new Solution3452_SumOfGoodNumbers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,3,2,1,5,4], k = 2
        // Output: 12
        int[] nums = new int[]{1, 3, 2, 1, 5, 4};
        int k = 2;
        int expected = 12;

        int actual = solution.sumOfGoodNumbers(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1], k = 1
        // Output: 2
        int[] nums = new int[]{2, 1};
        int k = 1;
        int expected = 2;

        int actual = solution.sumOfGoodNumbers(nums, k);

        assertEquals(expected, actual);
    }
}
