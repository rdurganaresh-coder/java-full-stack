package leetcode.heaps.lc_1424_diagonal_traverse_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1424_DiagonalTraverseIi_Approach1}.
 * Problem: Diagonal Traverse II - https://leetcode.com/problems/diagonal-traverse-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1424_DiagonalTraverseIi_Approach1Test {

    private final Solution1424_DiagonalTraverseIi_Approach1 solution = new Solution1424_DiagonalTraverseIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [[1,2,3],[4,5,6],[7,8,9]]
        // Output: [1,4,2,7,5,3,8,6,9]
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(1, 2, 3), List.of(4, 5, 6), List.of(7, 8, 9)));
        int[] expected = new int[]{1, 4, 2, 7, 5, 3, 8, 6, 9};

        int[] actual = solution.findDiagonalOrder(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [[1,2,3,4,5],[6,7],[8],[9,10,11],[12,13,14,15,16]]
        // Output: [1,6,2,8,7,3,9,4,12,10,5,13,11,14,15,16]
        List<List<Integer>> nums = new ArrayList<>(List.of(List.of(1, 2, 3, 4, 5), List.of(6, 7), List.of(8), List.of(9, 10, 11), List.of(12, 13, 14, 15, 16)));
        int[] expected = new int[]{1, 6, 2, 8, 7, 3, 9, 4, 12, 10, 5, 13, 11, 14, 15, 16};

        int[] actual = solution.findDiagonalOrder(nums);

        assertArrayEquals(expected, actual);
    }
}
