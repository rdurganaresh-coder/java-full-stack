package leetcode.math_bits.lc_2588_count_the_number_of_beautiful_subarrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2}.
 * Problem: Count the Number of Beautiful Subarrays - https://leetcode.com/problems/count-the-number-of-beautiful-subarrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2Test {

    private final Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2 solution = new Solution2588_CountTheNumberOfBeautifulSubarrays_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,3,1,2,4]
        // Output: 2
        int[] nums = new int[]{4, 3, 1, 2, 4};
        long expected = 2L;

        long actual = solution.beautifulSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,4]
        // Output: 0
        int[] nums = new int[]{1, 10, 4};
        long expected = 0L;

        long actual = solution.beautifulSubarrays(nums);

        assertEquals(expected, actual);
    }
}
