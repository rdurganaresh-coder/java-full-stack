package leetcode.dp.lc_1187_make_array_strictly_increasing.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1187_MakeArrayStrictlyIncreasing_Approach1}.
 * Problem: Make Array Strictly Increasing - https://leetcode.com/problems/make-array-strictly-increasing/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1187_MakeArrayStrictlyIncreasing_Approach1Test {

    private final Solution1187_MakeArrayStrictlyIncreasing_Approach1 solution = new Solution1187_MakeArrayStrictlyIncreasing_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [1,5,3,6,7], arr2 = [1,3,2,4]
        // Output: 1
        int[] arr1 = new int[]{1, 5, 3, 6, 7};
        int[] arr2 = new int[]{1, 3, 2, 4};
        int expected = 1;

        int actual = solution.makeArrayIncreasing(arr1, arr2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [1,5,3,6,7], arr2 = [4,3,1]
        // Output: 2
        int[] arr1 = new int[]{1, 5, 3, 6, 7};
        int[] arr2 = new int[]{4, 3, 1};
        int expected = 2;

        int actual = solution.makeArrayIncreasing(arr1, arr2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr1 = [1,5,3,6,7], arr2 = [1,6,3,3]
        // Output: -1
        int[] arr1 = new int[]{1, 5, 3, 6, 7};
        int[] arr2 = new int[]{1, 6, 3, 3};
        int expected = -1;

        int actual = solution.makeArrayIncreasing(arr1, arr2);

        assertEquals(expected, actual);
    }
}
