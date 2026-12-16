package leetcode.dp.lc_1787_make_the_xor_of_all_segments_equal_to_zero.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2}.
 * Problem: Make the XOR of All Segments Equal to Zero - https://leetcode.com/problems/make-the-xor-of-all-segments-equal-to-zero/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2Test {

    private final Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2 solution = new Solution1787_MakeTheXorOfAllSegmentsEqualToZero_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,0,3,0], k = 1
        // Output: 3
        int[] nums = new int[]{1, 2, 0, 3, 0};
        int k = 1;
        int expected = 3;

        int actual = solution.minChanges(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,4,5,2,1,7,3,4,7], k = 3
        // Output: 3
        int[] nums = new int[]{3, 4, 5, 2, 1, 7, 3, 4, 7};
        int k = 3;
        int expected = 3;

        int actual = solution.minChanges(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,4,1,2,5,1,2,6], k = 3
        // Output: 3
        int[] nums = new int[]{1, 2, 4, 1, 2, 5, 1, 2, 6};
        int k = 3;
        int expected = 3;

        int actual = solution.minChanges(nums, k);

        assertEquals(expected, actual);
    }
}
