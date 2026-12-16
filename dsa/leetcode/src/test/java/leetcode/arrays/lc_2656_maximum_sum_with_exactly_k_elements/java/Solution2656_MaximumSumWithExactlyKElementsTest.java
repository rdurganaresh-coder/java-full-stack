package leetcode.arrays.lc_2656_maximum_sum_with_exactly_k_elements.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2656_MaximumSumWithExactlyKElements}.
 * Problem: Maximum Sum With Exactly K Elements - https://leetcode.com/problems/maximum-sum-with-exactly-k-elements/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2656_MaximumSumWithExactlyKElementsTest {

    private final Solution2656_MaximumSumWithExactlyKElements solution = new Solution2656_MaximumSumWithExactlyKElements();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5], k = 3
        // Output: 18
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 3;
        int expected = 18;

        int actual = solution.maximizeSum(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,5,5], k = 2
        // Output: 11
        int[] nums = new int[]{5, 5, 5};
        int k = 2;
        int expected = 11;

        int actual = solution.maximizeSum(nums, k);

        assertEquals(expected, actual);
    }
}
