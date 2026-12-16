package leetcode.arrays.lc_3349_adjacent_increasing_subarrays_detection_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1}.
 * Problem: Adjacent Increasing Subarrays Detection I - https://leetcode.com/problems/adjacent-increasing-subarrays-detection-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1Test {

    private final Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1 solution = new Solution3349_AdjacentIncreasingSubarraysDetectionI_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [2,5,7,8,9,2,3,4,3,1], k = 3
        // Output: true
        List<Integer> nums = new ArrayList<>(List.of(2, 5, 7, 8, 9, 2, 3, 4, 3, 1));
        int k = 3;
        boolean expected = true;

        boolean actual = solution.hasIncreasingSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,2,3,4,4,4,4,5,6,7], k = 5
        // Output: false
        List<Integer> nums = new ArrayList<>(List.of(1, 2, 3, 4, 4, 4, 4, 5, 6, 7));
        int k = 5;
        boolean expected = false;

        boolean actual = solution.hasIncreasingSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
