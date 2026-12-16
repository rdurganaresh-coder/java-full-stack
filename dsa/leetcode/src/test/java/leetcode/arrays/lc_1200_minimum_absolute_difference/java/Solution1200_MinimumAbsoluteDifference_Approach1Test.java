package leetcode.arrays.lc_1200_minimum_absolute_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1200_MinimumAbsoluteDifference_Approach1}.
 * Problem: Minimum Absolute Difference - https://leetcode.com/problems/minimum-absolute-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1200_MinimumAbsoluteDifference_Approach1Test {

    private final Solution1200_MinimumAbsoluteDifference_Approach1 solution = new Solution1200_MinimumAbsoluteDifference_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = [4,2,1,3]
        // Output: [[1,2],[2,3],[3,4]]
        int[] arr = new int[]{4, 2, 1, 3};
        List<List<Integer>> expected = List.of(List.of(1, 2), List.of(2, 3), List.of(3, 4));

        List<List<Integer>> actual = solution.minimumAbsDifference(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = [1,3,6,10,15]
        // Output: [[1,3]]
        int[] arr = new int[]{1, 3, 6, 10, 15};
        List<List<Integer>> expected = List.of(List.of(1, 3));

        List<List<Integer>> actual = solution.minimumAbsDifference(arr);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  arr = [3,8,-10,23,19,-4,-14,27]
        // Output: [[-14,-10],[19,23],[23,27]]
        int[] arr = new int[]{3, 8, -10, 23, 19, -4, -14, 27};
        List<List<Integer>> expected = List.of(List.of(-14, -10), List.of(19, 23), List.of(23, 27));

        List<List<Integer>> actual = solution.minimumAbsDifference(arr);

        assertEquals(expected, actual);
    }
}
