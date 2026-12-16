package leetcode.dp.lc_1526_minimum_number_of_increments_on_subarrays_to_form_a_target_arr.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1}.
 * Problem: Minimum Number of Increments on Subarrays to Form a Target Array - https://leetcode.com/problems/minimum-number-of-increments-on-subarrays-to-form-a-target-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1Test {

    private final Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1 solution = new Solution1526_MinimumNumberOfIncrementsOnSubarraysToFormATargetArray_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = [1,2,3,2,1]
        // Output: 3
        int[] target = new int[]{1, 2, 3, 2, 1};
        int expected = 3;

        int actual = solution.minNumberOperations(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = [3,1,1,2]
        // Output: 4
        int[] target = new int[]{3, 1, 1, 2};
        int expected = 4;

        int actual = solution.minNumberOperations(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  target = [3,1,5,4,2]
        // Output: 7
        int[] target = new int[]{3, 1, 5, 4, 2};
        int expected = 7;

        int actual = solution.minNumberOperations(target);

        assertEquals(expected, actual);
    }
}
