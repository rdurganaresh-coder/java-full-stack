package leetcode.two_pointers.lc_2090_k_radius_subarray_averages.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2090_KRadiusSubarrayAverages}.
 * Problem: K Radius Subarray Averages - https://leetcode.com/problems/k-radius-subarray-averages/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2090_KRadiusSubarrayAveragesTest {

    private final Solution2090_KRadiusSubarrayAverages solution = new Solution2090_KRadiusSubarrayAverages();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [7,4,3,9,1,8,5,2,6], k = 3
        // Output: [-1,-1,-1,5,4,4,-1,-1,-1]
        int[] nums = new int[]{7, 4, 3, 9, 1, 8, 5, 2, 6};
        int k = 3;
        int[] expected = new int[]{-1, -1, -1, 5, 4, 4, -1, -1, -1};

        int[] actual = solution.getAverages(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [100000], k = 0
        // Output: [100000]
        int[] nums = new int[]{100000};
        int k = 0;
        int[] expected = new int[]{100000};

        int[] actual = solution.getAverages(nums, k);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [8], k = 100000
        // Output: [-1]
        int[] nums = new int[]{8};
        int k = 100000;
        int[] expected = new int[]{-1};

        int[] actual = solution.getAverages(nums, k);

        assertArrayEquals(expected, actual);
    }
}
