package leetcode.arrays.lc_2874_maximum_value_of_an_ordered_triplet_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1}.
 * Problem: Maximum Value of an Ordered Triplet II - https://leetcode.com/problems/maximum-value-of-an-ordered-triplet-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1Test {

    private final Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1 solution = new Solution2874_MaximumValueOfAnOrderedTripletIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [12,6,1,2,7]
        // Output: 77
        int[] nums = new int[]{12, 6, 1, 2, 7};
        long expected = 77L;

        long actual = solution.maximumTripletValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [1,10,3,4,19]
        // Output: 133
        int[] nums = new int[]{1, 10, 3, 4, 19};
        long expected = 133L;

        long actual = solution.maximumTripletValue(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [1,2,3]
        // Output: 0
        int[] nums = new int[]{1, 2, 3};
        long expected = 0L;

        long actual = solution.maximumTripletValue(nums);

        assertEquals(expected, actual);
    }
}
