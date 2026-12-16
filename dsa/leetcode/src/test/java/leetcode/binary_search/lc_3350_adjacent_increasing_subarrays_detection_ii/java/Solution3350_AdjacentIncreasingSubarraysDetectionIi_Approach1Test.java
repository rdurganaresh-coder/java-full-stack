package leetcode.binary_search.lc_3350_adjacent_increasing_subarrays_detection_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1}.
 * Problem: Adjacent Increasing Subarrays Detection II - https://leetcode.com/problems/adjacent-increasing-subarrays-detection-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1Test {

    private final Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1 solution = new Solution3350_AdjacentIncreasingSubarraysDetectionIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,7,8,9,2,3,4,3,1]
        // Output: 3
        List<Integer> nums = new ArrayList<>(List.of(2, 5, 7, 8, 9, 2, 3, 4, 3, 1));
        int expected = 3;

        int actual = solution.maxIncreasingSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,4,4,4,5,6,7]
        // Output: 2
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 4, 4, 4, 5, 6, 7));
        int expected = 2;

        int actual = solution.maxIncreasingSubarrays(nums);

        assertEquals(expected, actual);
    }
}
