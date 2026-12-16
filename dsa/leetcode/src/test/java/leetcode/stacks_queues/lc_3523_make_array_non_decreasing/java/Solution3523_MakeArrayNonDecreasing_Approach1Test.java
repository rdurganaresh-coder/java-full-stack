package leetcode.stacks_queues.lc_3523_make_array_non_decreasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3523_MakeArrayNonDecreasing_Approach1}.
 * Problem: Make Array Non-decreasing - https://leetcode.com/problems/make-array-non-decreasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3523_MakeArrayNonDecreasing_Approach1Test {

    private final Solution3523_MakeArrayNonDecreasing_Approach1 solution = new Solution3523_MakeArrayNonDecreasing_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,5,3,5]
        // Output: 3
        int[] nums = new int[]{4, 2, 5, 3, 5};
        int expected = 3;

        int actual = solution.maximumPossibleSize(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3]
        // Output: 3
        int[] nums = new int[]{1, 2, 3};
        int expected = 3;

        int actual = solution.maximumPossibleSize(nums);

        assertEquals(expected, actual);
    }
}
