package leetcode.binary_search.lc_1385_find_the_distance_value_between_two_arrays.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3}.
 * Problem: Find the Distance Value Between Two Arrays - https://leetcode.com/problems/find-the-distance-value-between-two-arrays/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3Test {

    private final Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3 solution = new Solution1385_FindTheDistanceValueBetweenTwoArrays_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr1 = [4,5,8], arr2 = [10,9,1,8], d = 2
        // Output: 2
        int[] arr1 = new int[]{4, 5, 8};
        int[] arr2 = new int[]{10, 9, 1, 8};
        int d = 2;
        int expected = 2;

        int actual = solution.findTheDistanceValue(arr1, arr2, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr1 = [1,4,2,3], arr2 = [-4,-3,6,10,20,30], d = 3
        // Output: 2
        int[] arr1 = new int[]{1, 4, 2, 3};
        int[] arr2 = new int[]{-4, -3, 6, 10, 20, 30};
        int d = 3;
        int expected = 2;

        int actual = solution.findTheDistanceValue(arr1, arr2, d);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr1 = [2,1,100,3], arr2 = [-5,-2,10,-3,7], d = 6
        // Output: 1
        int[] arr1 = new int[]{2, 1, 100, 3};
        int[] arr2 = new int[]{-5, -2, 10, -3, 7};
        int d = 6;
        int expected = 1;

        int actual = solution.findTheDistanceValue(arr1, arr2, d);

        assertEquals(expected, actual);
    }
}
