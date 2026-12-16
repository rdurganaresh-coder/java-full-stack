package leetcode.two_pointers.lc_1248_count_number_of_nice_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1248_CountNumberOfNiceSubarrays_Approach2}.
 * Problem: Count Number of Nice Subarrays - https://leetcode.com/problems/count-number-of-nice-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1248_CountNumberOfNiceSubarrays_Approach2Test {

    private final Solution1248_CountNumberOfNiceSubarrays_Approach2 solution = new Solution1248_CountNumberOfNiceSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,2,1,1], k = 3
        // Output: 2
        int[] nums = new int[]{1, 1, 2, 1, 1};
        int k = 3;
        int expected = 2;

        int actual = solution.numberOfSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,4,6], k = 1
        // Output: 0
        int[] nums = new int[]{2, 4, 6};
        int k = 1;
        int expected = 0;

        int actual = solution.numberOfSubarrays(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [2,2,2,1,2,2,1,2,2,2], k = 2
        // Output: 16
        int[] nums = new int[]{2, 2, 2, 1, 2, 2, 1, 2, 2, 2};
        int k = 2;
        int expected = 16;

        int actual = solution.numberOfSubarrays(nums, k);

        assertEquals(expected, actual);
    }
}
