package leetcode.heaps.lc_2344_minimum_deletions_to_make_array_divisible.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2344_MinimumDeletionsToMakeArrayDivisible}.
 * Problem: Minimum Deletions to Make Array Divisible - https://leetcode.com/problems/minimum-deletions-to-make-array-divisible/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2344_MinimumDeletionsToMakeArrayDivisibleTest {

    private final Solution2344_MinimumDeletionsToMakeArrayDivisible solution = new Solution2344_MinimumDeletionsToMakeArrayDivisible();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,3,2,4,3], numsDivide = [9,6,9,3,15]
        // Output: 2
        int[] nums = new int[]{2, 3, 2, 4, 3};
        int[] numsDivide = new int[]{9, 6, 9, 3, 15};
        int expected = 2;

        int actual = solution.minOperations(nums, numsDivide);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,6], numsDivide = [8,2,6,10]
        // Output: -1
        int[] nums = new int[]{4, 3, 6};
        int[] numsDivide = new int[]{8, 2, 6, 10};
        int expected = -1;

        int actual = solution.minOperations(nums, numsDivide);

        assertEquals(expected, actual);
    }
}
