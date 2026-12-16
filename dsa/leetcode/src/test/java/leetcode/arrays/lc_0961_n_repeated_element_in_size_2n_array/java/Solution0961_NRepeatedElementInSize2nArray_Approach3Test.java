package leetcode.arrays.lc_0961_n_repeated_element_in_size_2n_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0961_NRepeatedElementInSize2nArray_Approach3}.
 * Problem: N-Repeated Element in Size 2N Array - https://leetcode.com/problems/n-repeated-element-in-size-2n-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0961_NRepeatedElementInSize2nArray_Approach3Test {

    private final Solution0961_NRepeatedElementInSize2nArray_Approach3 solution = new Solution0961_NRepeatedElementInSize2nArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [1,2,3,3]
        // Output: 3
        int[] nums = new int[]{1, 2, 3, 3};
        int expected = 3;

        int actual = solution.repeatedNTimes(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,1,2,5,3,2]
        // Output: 2
        int[] nums = new int[]{2, 1, 2, 5, 3, 2};
        int expected = 2;

        int actual = solution.repeatedNTimes(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = [5,1,5,2,5,3,5,4]
        // Output: 5
        int[] nums = new int[]{5, 1, 5, 2, 5, 3, 5, 4};
        int expected = 5;

        int actual = solution.repeatedNTimes(nums);

        assertEquals(expected, actual);
    }
}
