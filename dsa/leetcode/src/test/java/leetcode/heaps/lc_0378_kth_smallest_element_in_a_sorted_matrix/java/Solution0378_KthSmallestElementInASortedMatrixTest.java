package leetcode.heaps.lc_0378_kth_smallest_element_in_a_sorted_matrix.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0378_KthSmallestElementInASortedMatrix}.
 * Problem: Kth Smallest Element in a Sorted Matrix - https://leetcode.com/problems/kth-smallest-element-in-a-sorted-matrix/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0378_KthSmallestElementInASortedMatrixTest {

    private final Solution0378_KthSmallestElementInASortedMatrix solution = new Solution0378_KthSmallestElementInASortedMatrix();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  matrix = [[1,5,9],[10,11,13],[12,13,15]], k = 8
        // Output: 13
        int[][] matrix = new int[][]{{1, 5, 9}, {10, 11, 13}, {12, 13, 15}};
        int k = 8;
        int expected = 13;

        int actual = solution.kthSmallest(matrix, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  matrix = [[-5]], k = 1
        // Output: -5
        int[][] matrix = new int[][]{{-5}};
        int k = 1;
        int expected = -5;

        int actual = solution.kthSmallest(matrix, k);

        assertEquals(expected, actual);
    }
}
