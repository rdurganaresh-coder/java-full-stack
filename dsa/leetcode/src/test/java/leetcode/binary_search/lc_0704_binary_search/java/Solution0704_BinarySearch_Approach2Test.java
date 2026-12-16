package leetcode.binary_search.lc_0704_binary_search.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0704_BinarySearch_Approach2}.
 * Problem: Binary Search - https://leetcode.com/problems/binary-search/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0704_BinarySearch_Approach2Test {

    private final Solution0704_BinarySearch_Approach2 solution = new Solution0704_BinarySearch_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [-1,0,3,5,9,12], target = 9
        // Output: 4
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        int target = 9;
        int expected = 4;

        int actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [-1,0,3,5,9,12], target = 2
        // Output: -1
        int[] nums = new int[]{-1, 0, 3, 5, 9, 12};
        int target = 2;
        int expected = -1;

        int actual = solution.search(nums, target);

        assertEquals(expected, actual);
    }
}
