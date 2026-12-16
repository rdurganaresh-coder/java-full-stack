package leetcode.dp.lc_2750_ways_to_split_array_into_good_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2750_WaysToSplitArrayIntoGoodSubarrays}.
 * Problem: Ways to Split Array Into Good Subarrays - https://leetcode.com/problems/ways-to-split-array-into-good-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2750_WaysToSplitArrayIntoGoodSubarraysTest {

    private final Solution2750_WaysToSplitArrayIntoGoodSubarrays solution = new Solution2750_WaysToSplitArrayIntoGoodSubarrays();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,0,0,1]
        // Output: 3
        int[] nums = new int[]{0, 1, 0, 0, 1};
        int expected = 3;

        int actual = solution.numberOfGoodSubarraySplits(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,1,0]
        // Output: 1
        int[] nums = new int[]{0, 1, 0};
        int expected = 1;

        int actual = solution.numberOfGoodSubarraySplits(nums);

        assertEquals(expected, actual);
    }
}
