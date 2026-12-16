package leetcode.heaps.lc_3049_earliest_second_to_mark_indices_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3049_EarliestSecondToMarkIndicesIi_Approach2}.
 * Problem: Earliest Second to Mark Indices II - https://leetcode.com/problems/earliest-second-to-mark-indices-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3049_EarliestSecondToMarkIndicesIi_Approach2Test {

    private final Solution3049_EarliestSecondToMarkIndicesIi_Approach2 solution = new Solution3049_EarliestSecondToMarkIndicesIi_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,2,3], changeIndices = [1,3,2,2,2,2,3]
        // Output: 6
        int[] nums = new int[]{3, 2, 3};
        int[] changeIndices = new int[]{1, 3, 2, 2, 2, 2, 3};
        int expected = 6;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0,0,1,2], changeIndices = [1,2,1,2,1,2,1,2]
        // Output: 7
        int[] nums = new int[]{0, 0, 1, 2};
        int[] changeIndices = new int[]{1, 2, 1, 2, 1, 2, 1, 2};
        int expected = 7;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3], changeIndices = [1,2,3]
        // Output: -1
        int[] nums = new int[]{1, 2, 3};
        int[] changeIndices = new int[]{1, 2, 3};
        int expected = -1;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }
}
