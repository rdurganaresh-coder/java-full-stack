package leetcode.binary_search.lc_2967_minimum_cost_to_make_array_equalindromic.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2967_MinimumCostToMakeArrayEqualindromic}.
 * Problem: Minimum Cost to Make Array Equalindromic - https://leetcode.com/problems/minimum-cost-to-make-array-equalindromic/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2967_MinimumCostToMakeArrayEqualindromicTest {

    private final Solution2967_MinimumCostToMakeArrayEqualindromic solution = new Solution2967_MinimumCostToMakeArrayEqualindromic();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,5]
        // Output: 6
        int[] nums = new int[]{1, 2, 3, 4, 5};
        long expected = 6L;

        long actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [10,12,13,14,15]
        // Output: 11
        int[] nums = new int[]{10, 12, 13, 14, 15};
        long expected = 11L;

        long actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [22,33,22,33,22]
        // Output: 22
        int[] nums = new int[]{22, 33, 22, 33, 22};
        long expected = 22L;

        long actual = solution.minimumCost(nums);

        assertEquals(expected, actual);
    }
}
