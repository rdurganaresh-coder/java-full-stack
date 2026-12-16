package leetcode.dp.lc_0718_maximum_length_of_repeated_subarray.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0718_MaximumLengthOfRepeatedSubarray_Approach3}.
 * Problem: Maximum Length of Repeated Subarray - https://leetcode.com/problems/maximum-length-of-repeated-subarray/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0718_MaximumLengthOfRepeatedSubarray_Approach3Test {

    private final Solution0718_MaximumLengthOfRepeatedSubarray_Approach3 solution = new Solution0718_MaximumLengthOfRepeatedSubarray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums1 = [1,2,3,2,1], nums2 = [3,2,1,4,7]
        // Output: 3
        int[] A = new int[]{1, 2, 3, 2, 1};
        int[] B = new int[]{3, 2, 1, 4, 7};
        int expected = 3;

        int actual = solution.findLength(A, B);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums1 = [0,0,0,0,0], nums2 = [0,0,0,0,0]
        // Output: 5
        int[] A = new int[]{0, 0, 0, 0, 0};
        int[] B = new int[]{0, 0, 0, 0, 0};
        int expected = 5;

        int actual = solution.findLength(A, B);

        assertEquals(expected, actual);
    }
}
