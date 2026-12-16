package leetcode.binary_search.lc_1889_minimum_space_wasted_from_packaging.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1889_MinimumSpaceWastedFromPackaging_Approach2}.
 * Problem: Minimum Space Wasted From Packaging - https://leetcode.com/problems/minimum-space-wasted-from-packaging/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1889_MinimumSpaceWastedFromPackaging_Approach2Test {

    private final Solution1889_MinimumSpaceWastedFromPackaging_Approach2 solution = new Solution1889_MinimumSpaceWastedFromPackaging_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  packages = [2,3,5], boxes = [[4,8],[2,8]]
        // Output: 6
        int[] packages = new int[]{2, 3, 5};
        int[][] supplierAndBoxes = new int[][]{{4, 8}, {2, 8}};
        int expected = 6;

        int actual = solution.minWastedSpace(packages, supplierAndBoxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  packages = [2,3,5], boxes = [[1,4],[2,3],[3,4]]
        // Output: -1
        int[] packages = new int[]{2, 3, 5};
        int[][] supplierAndBoxes = new int[][]{{1, 4}, {2, 3}, {3, 4}};
        int expected = -1;

        int actual = solution.minWastedSpace(packages, supplierAndBoxes);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  packages = [3,5,8,10,11,12], boxes = [[12],[11,9],[10,5,14]]
        // Output: 9
        int[] packages = new int[]{3, 5, 8, 10, 11, 12};
        int[][] supplierAndBoxes = new int[][]{{12}, {11, 9}, {10, 5, 14}};
        int expected = 9;

        int actual = solution.minWastedSpace(packages, supplierAndBoxes);

        assertEquals(expected, actual);
    }
}
