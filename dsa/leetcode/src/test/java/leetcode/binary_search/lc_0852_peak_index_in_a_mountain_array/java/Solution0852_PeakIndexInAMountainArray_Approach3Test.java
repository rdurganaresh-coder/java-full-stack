package leetcode.binary_search.lc_0852_peak_index_in_a_mountain_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0852_PeakIndexInAMountainArray_Approach3}.
 * Problem: Peak Index in a Mountain Array - https://leetcode.com/problems/peak-index-in-a-mountain-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0852_PeakIndexInAMountainArray_Approach3Test {

    private final Solution0852_PeakIndexInAMountainArray_Approach3 solution = new Solution0852_PeakIndexInAMountainArray_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [0,1,0]
        // Output: 1
        int[] arr = new int[]{0, 1, 0};
        int expected = 1;

        int actual = solution.peakIndexInMountainArray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [0,2,1,0]
        // Output: 1
        int[] arr = new int[]{0, 2, 1, 0};
        int expected = 1;

        int actual = solution.peakIndexInMountainArray(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [0,10,5,2]
        // Output: 1
        int[] arr = new int[]{0, 10, 5, 2};
        int expected = 1;

        int actual = solution.peakIndexInMountainArray(arr);

        assertEquals(expected, actual);
    }
}
