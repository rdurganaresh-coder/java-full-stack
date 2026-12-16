package leetcode.arrays.lc_2975_maximum_square_area_by_removing_fences_from_a_field.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3}.
 * Problem: Maximum Square Area by Removing Fences From a Field - https://leetcode.com/problems/maximum-square-area-by-removing-fences-from-a-field/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3Test {

    private final Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3 solution = new Solution2975_MaximumSquareAreaByRemovingFencesFromAField_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  m = 4, n = 3, hFences = [2,3], vFences = [2]
        // Output: 4
        int m = 4;
        int n = 3;
        int[] hFences = new int[]{2, 3};
        int[] vFences = new int[]{2};
        int expected = 4;

        int actual = solution.maximizeSquareArea(m, n, hFences, vFences);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  m = 6, n = 7, hFences = [2], vFences = [4]
        // Output: -1
        int m = 6;
        int n = 7;
        int[] hFences = new int[]{2};
        int[] vFences = new int[]{4};
        int expected = -1;

        int actual = solution.maximizeSquareArea(m, n, hFences, vFences);

        assertEquals(expected, actual);
    }
}
