package leetcode.dp.lc_2809_minimum_time_to_make_array_sum_at_most_x.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2809_MinimumTimeToMakeArraySumAtMostX}.
 * Problem: Minimum Time to Make Array Sum At Most x - https://leetcode.com/problems/minimum-time-to-make-array-sum-at-most-x/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2809_MinimumTimeToMakeArraySumAtMostXTest {

    private final Solution2809_MinimumTimeToMakeArraySumAtMostX solution = new Solution2809_MinimumTimeToMakeArraySumAtMostX();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3], nums2 = [1,2,3], x = 4
        // Output: 3
        List<Integer> nums1 = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> nums2 = new ArrayList<>(List.of(1, 2, 3));
        int x = 4;
        int expected = 3;

        int actual = solution.minimumTime(nums1, nums2, x);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [1,2,3], nums2 = [3,3,3], x = 4
        // Output: -1
        List<Integer> nums1 = new ArrayList<>(List.of(1, 2, 3));
        List<Integer> nums2 = new ArrayList<>(List.of(3, 3, 3));
        int x = 4;
        int expected = -1;

        int actual = solution.minimumTime(nums1, nums2, x);

        assertEquals(expected, actual);
    }
}
