package leetcode.binary_search.lc_1712_ways_to_split_array_into_three_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1712_WaysToSplitArrayIntoThreeSubarrays}.
 * Problem: Ways to Split Array Into Three Subarrays - https://leetcode.com/problems/ways-to-split-array-into-three-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1712_WaysToSplitArrayIntoThreeSubarraysTest {

    private final Solution1712_WaysToSplitArrayIntoThreeSubarrays solution = new Solution1712_WaysToSplitArrayIntoThreeSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1]
        // Output: 1
        int[] nums = new int[]{1, 1, 1};
        int expected = 1;

        int actual = solution.waysToSplit(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,2,2,5,0]
        // Output: 3
        int[] nums = new int[]{1, 2, 2, 2, 5, 0};
        int expected = 3;

        int actual = solution.waysToSplit(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,1]
        // Output: 0
        int[] nums = new int[]{3, 2, 1};
        int expected = 0;

        int actual = solution.waysToSplit(nums);

        assertEquals(expected, actual);
    }
}
