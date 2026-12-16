package leetcode.arrays.lc_1287_element_appearing_more_than_25_in_sorted_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2}.
 * Problem: Element Appearing More Than 25% In Sorted Array - https://leetcode.com/problems/element-appearing-more-than-25-in-sorted-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2Test {

    private final Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2 solution = new Solution1287_ElementAppearingMoreThan25InSortedArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [1,2,2,6,6,6,6,7,10]
        // Output: 6
        int[] arr = new int[]{1, 2, 2, 6, 6, 6, 6, 7, 10};
        int expected = 6;

        int actual = solution.findSpecialInteger(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,1]
        // Output: 1
        int[] arr = new int[]{1, 1};
        int expected = 1;

        int actual = solution.findSpecialInteger(arr);

        assertEquals(expected, actual);
    }
}
