package leetcode.binary_search.lc_3048_earliest_second_to_mark_indices_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3048_EarliestSecondToMarkIndicesI}.
 * Problem: Earliest Second to Mark Indices I - https://leetcode.com/problems/earliest-second-to-mark-indices-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3048_EarliestSecondToMarkIndicesITest {

    private final Solution3048_EarliestSecondToMarkIndicesI solution = new Solution3048_EarliestSecondToMarkIndicesI();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,2,0], changeIndices = [2,2,2,2,3,2,2,1]
        // Output: 8
        int[] nums = new int[]{2, 2, 0};
        int[] changeIndices = new int[]{2, 2, 2, 2, 3, 2, 2, 1};
        int expected = 8;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,3], changeIndices = [1,1,1,2,1,1,1]
        // Output: 6
        int[] nums = new int[]{1, 3};
        int[] changeIndices = new int[]{1, 1, 1, 2, 1, 1, 1};
        int expected = 6;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [0,1], changeIndices = [2,2,2]
        // Output: -1
        int[] nums = new int[]{0, 1};
        int[] changeIndices = new int[]{2, 2, 2};
        int expected = -1;

        int actual = solution.earliestSecondToMarkIndices(nums, changeIndices);

        assertEquals(expected, actual);
    }
}
