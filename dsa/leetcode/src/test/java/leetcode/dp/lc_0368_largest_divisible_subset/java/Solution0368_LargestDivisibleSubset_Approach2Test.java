package leetcode.dp.lc_0368_largest_divisible_subset.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0368_LargestDivisibleSubset_Approach2}.
 * Problem: Largest Divisible Subset - https://leetcode.com/problems/largest-divisible-subset/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0368_LargestDivisibleSubset_Approach2Test {

    private final Solution0368_LargestDivisibleSubset_Approach2 solution = new Solution0368_LargestDivisibleSubset_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3]
        // Output: [1,2]
        int[] nums = new int[]{1, 2, 3};
        List<Integer> expected = List.of(1, 2);

        List<Integer> actual = solution.largestDivisibleSubset(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,4,8]
        // Output: [1,2,4,8]
        int[] nums = new int[]{1, 2, 4, 8};
        List<Integer> expected = List.of(1, 2, 4, 8);

        List<Integer> actual = solution.largestDivisibleSubset(nums);

        assertEquals(expected, actual);
    }
}
