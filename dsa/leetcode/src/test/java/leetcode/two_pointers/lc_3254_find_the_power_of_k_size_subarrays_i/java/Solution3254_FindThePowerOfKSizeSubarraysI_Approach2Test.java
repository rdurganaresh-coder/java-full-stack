package leetcode.two_pointers.lc_3254_find_the_power_of_k_size_subarrays_i.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3254_FindThePowerOfKSizeSubarraysI_Approach2}.
 * Problem: Find the Power of K-Size Subarrays I - https://leetcode.com/problems/find-the-power-of-k-size-subarrays-i/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3254_FindThePowerOfKSizeSubarraysI_Approach2Test {

    private final Solution3254_FindThePowerOfKSizeSubarraysI_Approach2 solution = new Solution3254_FindThePowerOfKSizeSubarraysI_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,4,3,2,5], k = 3
        // Output: [3,4,-1,-1,-1]
        int[] nums = new int[]{1, 2, 3, 4, 3, 2, 5};
        int k = 3;
        int[] expected = new int[]{3, 4, -1, -1, -1};

        int[] actual = solution.resultsArray(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,2,2,2,2], k = 4
        // Output: [-1,-1]
        int[] nums = new int[]{2, 2, 2, 2, 2};
        int k = 4;
        int[] expected = new int[]{-1, -1};

        int[] actual = solution.resultsArray(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [3,2,3,2,3,2], k = 2
        // Output: [-1,3,-1,3,-1]
        int[] nums = new int[]{3, 2, 3, 2, 3, 2};
        int k = 2;
        int[] expected = new int[]{-1, 3, -1, 3, -1};

        int[] actual = solution.resultsArray(nums, k);

        assertArrayEquals(expected, actual);
    }
}
