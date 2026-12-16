package leetcode.trees.lc_2261_k_divisible_elements_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2261_KDivisibleElementsSubarrays}.
 * Problem: K Divisible Elements Subarrays - https://leetcode.com/problems/k-divisible-elements-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2261_KDivisibleElementsSubarraysTest {

    private final Solution2261_KDivisibleElementsSubarrays solution = new Solution2261_KDivisibleElementsSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,3,2,2], k = 2, p = 2
        // Output: 11
        int[] nums = new int[]{2, 3, 3, 2, 2};
        int k = 2;
        int p = 2;
        int expected = 11;

        int actual = solution.countDistinct(nums, k, p);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4], k = 4, p = 1
        // Output: 10
        int[] nums = new int[]{1, 2, 3, 4};
        int k = 4;
        int p = 1;
        int expected = 10;

        int actual = solution.countDistinct(nums, k, p);

        assertEquals(expected, actual);
    }
}
