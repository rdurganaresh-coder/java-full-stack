package leetcode.two_pointers.lc_2537_count_the_number_of_good_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2537_CountTheNumberOfGoodSubarrays_Approach3}.
 * Problem: Count the Number of Good Subarrays - https://leetcode.com/problems/count-the-number-of-good-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2537_CountTheNumberOfGoodSubarrays_Approach3Test {

    private final Solution2537_CountTheNumberOfGoodSubarrays_Approach3 solution = new Solution2537_CountTheNumberOfGoodSubarrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,1,1,1,1], k = 10
        // Output: 1
        int[] nums = new int[]{1, 1, 1, 1, 1};
        int k = 10;
        long expected = 1L;

        long actual = solution.countGood(nums, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [3,1,4,3,2,2,4], k = 2
        // Output: 4
        int[] nums = new int[]{3, 1, 4, 3, 2, 2, 4};
        int k = 2;
        long expected = 4L;

        long actual = solution.countGood(nums, k);

        assertEquals(expected, actual);
    }
}
