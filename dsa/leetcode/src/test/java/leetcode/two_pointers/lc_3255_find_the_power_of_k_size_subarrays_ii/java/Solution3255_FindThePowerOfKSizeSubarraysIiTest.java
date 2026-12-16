package leetcode.two_pointers.lc_3255_find_the_power_of_k_size_subarrays_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3255_FindThePowerOfKSizeSubarraysIi}.
 * Problem: Find the Power of K-Size Subarrays II - https://leetcode.com/problems/find-the-power-of-k-size-subarrays-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3255_FindThePowerOfKSizeSubarraysIiTest {

    private final Solution3255_FindThePowerOfKSizeSubarraysIi solution = new Solution3255_FindThePowerOfKSizeSubarraysIi();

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
