package leetcode.heaps.lc_3478_choose_k_elements_with_maximum_sum.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3478_ChooseKElementsWithMaximumSum_Approach2}.
 * Problem: Choose K Elements With Maximum Sum - https://leetcode.com/problems/choose-k-elements-with-maximum-sum/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3478_ChooseKElementsWithMaximumSum_Approach2Test {

    private final Solution3478_ChooseKElementsWithMaximumSum_Approach2 solution = new Solution3478_ChooseKElementsWithMaximumSum_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [4,2,1,5,3], nums2 = [10,20,30,40,50], k = 2
        // Output: [80,30,0,80,50]
        int[] nums1 = new int[]{4, 2, 1, 5, 3};
        int[] nums2 = new int[]{10, 20, 30, 40, 50};
        int k = 2;
        long[] expected = new long[]{80L, 30L, 0L, 80L, 50L};

        long[] actual = solution.findMaxSum(nums1, nums2, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [2,2,2,2], nums2 = [3,1,2,3], k = 1
        // Output: [0,0,0,0]
        int[] nums1 = new int[]{2, 2, 2, 2};
        int[] nums2 = new int[]{3, 1, 2, 3};
        int k = 1;
        long[] expected = new long[]{0L, 0L, 0L, 0L};

        long[] actual = solution.findMaxSum(nums1, nums2, k);

        assertArrayEquals(expected, actual);
    }
}
