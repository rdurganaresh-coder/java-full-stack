package leetcode.arrays.lc_2735_collecting_chocolates.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2735_CollectingChocolates}.
 * Problem: Collecting Chocolates - https://leetcode.com/problems/collecting-chocolates/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2735_CollectingChocolatesTest {

    private final Solution2735_CollectingChocolates solution = new Solution2735_CollectingChocolates();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [20,1,15], x = 5
        // Output: 13
        int[] nums = new int[]{20, 1, 15};
        int x = 5;
        long expected = 13L;

        long actual = solution.minCost(nums, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3], x = 4
        // Output: 6
        int[] nums = new int[]{1, 2, 3};
        int x = 4;
        long expected = 6L;

        long actual = solution.minCost(nums, x);

        assertEquals(expected, actual);
    }
}
