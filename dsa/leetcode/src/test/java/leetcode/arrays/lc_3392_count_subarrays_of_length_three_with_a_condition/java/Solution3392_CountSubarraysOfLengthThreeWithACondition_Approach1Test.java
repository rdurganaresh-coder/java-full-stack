package leetcode.arrays.lc_3392_count_subarrays_of_length_three_with_a_condition.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1}.
 * Problem: Count Subarrays of Length Three With a Condition - https://leetcode.com/problems/count-subarrays-of-length-three-with-a-condition/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1Test {

    private final Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1 solution = new Solution3392_CountSubarraysOfLengthThreeWithACondition_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,1,4,1]
        // Output: 1
        int[] nums = new int[]{1, 2, 1, 4, 1};
        int expected = 1;

        int actual = solution.countSubarrays(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,1,1]
        // Output: 0
        int[] nums = new int[]{1, 1, 1};
        int expected = 0;

        int actual = solution.countSubarrays(nums);

        assertEquals(expected, actual);
    }
}
