package leetcode.dp.lc_1621_number_of_sets_of_k_non_overlapping_line_segments.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2}.
 * Problem: Number of Sets of K Non-Overlapping Line Segments - https://leetcode.com/problems/number-of-sets-of-k-non-overlapping-line-segments/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2Test {

    private final Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2 solution = new Solution1621_NumberOfSetsOfKNonOverlappingLineSegments_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4, k = 2
        // Output: 5
        int n = 4;
        int k = 2;
        int expected = 5;

        int actual = solution.numberOfSets(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, k = 1
        // Output: 3
        int n = 3;
        int k = 1;
        int expected = 3;

        int actual = solution.numberOfSets(n, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 30, k = 7
        // Output: 796297179
        int n = 30;
        int k = 7;
        int expected = 796297179;

        int actual = solution.numberOfSets(n, k);

        assertEquals(expected, actual);
    }
}
