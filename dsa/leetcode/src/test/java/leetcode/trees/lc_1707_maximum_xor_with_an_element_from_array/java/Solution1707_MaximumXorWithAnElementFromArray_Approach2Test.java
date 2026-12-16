package leetcode.trees.lc_1707_maximum_xor_with_an_element_from_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1707_MaximumXorWithAnElementFromArray_Approach2}.
 * Problem: Maximum XOR With an Element From Array - https://leetcode.com/problems/maximum-xor-with-an-element-from-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1707_MaximumXorWithAnElementFromArray_Approach2Test {

    private final Solution1707_MaximumXorWithAnElementFromArray_Approach2 solution = new Solution1707_MaximumXorWithAnElementFromArray_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [0,1,2,3,4], queries = [[3,1],[1,3],[5,6]]
        // Output: [3,3,7]
        int[] nums = new int[]{0, 1, 2, 3, 4};
        int[][] queries = new int[][]{{3, 1}, {1, 3}, {5, 6}};
        int[] expected = new int[]{3, 3, 7};

        int[] actual = solution.maximizeXor(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [5,2,4,6,6,3], queries = [[12,4],[8,1],[6,3]]
        // Output: [15,-1,5]
        int[] nums = new int[]{5, 2, 4, 6, 6, 3};
        int[][] queries = new int[][]{{12, 4}, {8, 1}, {6, 3}};
        int[] expected = new int[]{15, -1, 5};

        int[] actual = solution.maximizeXor(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
