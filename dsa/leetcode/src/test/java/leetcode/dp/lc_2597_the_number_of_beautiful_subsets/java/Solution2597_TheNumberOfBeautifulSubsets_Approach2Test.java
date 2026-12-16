package leetcode.dp.lc_2597_the_number_of_beautiful_subsets.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2597_TheNumberOfBeautifulSubsets_Approach2}.
 * Problem: The Number of Beautiful Subsets - https://leetcode.com/problems/the-number-of-beautiful-subsets/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2597_TheNumberOfBeautifulSubsets_Approach2Test {

    private final Solution2597_TheNumberOfBeautifulSubsets_Approach2 solution = new Solution2597_TheNumberOfBeautifulSubsets_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,4,6], k = 2
        // Output: 4
        int[] nums = new int[]{2, 4, 6};
        int k = 2;
        int expected = 4;

        int actual = solution.beautifulSubsets(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1], k = 1
        // Output: 1
        int[] nums = new int[]{1};
        int k = 1;
        int expected = 1;

        int actual = solution.beautifulSubsets(nums, k);

        assertEquals(expected, actual);
    }
}
