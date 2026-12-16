package leetcode.arrays.lc_2239_find_closest_number_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2239_FindClosestNumberToZero}.
 * Problem: Find Closest Number to Zero - https://leetcode.com/problems/find-closest-number-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2239_FindClosestNumberToZeroTest {

    private final Solution2239_FindClosestNumberToZero solution = new Solution2239_FindClosestNumberToZero();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-4,-2,1,4,8]
        // Output: 1
        int[] nums = new int[]{-4, -2, 1, 4, 8};
        int expected = 1;

        int actual = solution.findClosestNumber(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,-1,1]
        // Output: 1
        int[] nums = new int[]{2, -1, 1};
        int expected = 1;

        int actual = solution.findClosestNumber(nums);

        assertEquals(expected, actual);
    }
}
