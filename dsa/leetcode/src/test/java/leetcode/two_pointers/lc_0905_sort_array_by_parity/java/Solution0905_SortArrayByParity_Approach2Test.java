package leetcode.two_pointers.lc_0905_sort_array_by_parity.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0905_SortArrayByParity_Approach2}.
 * Problem: Sort Array By Parity - https://leetcode.com/problems/sort-array-by-parity/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0905_SortArrayByParity_Approach2Test {

    private final Solution0905_SortArrayByParity_Approach2 solution = new Solution0905_SortArrayByParity_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,1,2,4]
        // Output: [2,4,3,1]
        int[] nums = new int[]{3, 1, 2, 4};
        int[] expected = new int[]{2, 4, 3, 1};

        int[] actual = solution.sortArrayByParity(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [0]
        // Output: [0]
        int[] nums = new int[]{0};
        int[] expected = new int[]{0};

        int[] actual = solution.sortArrayByParity(nums);

        assertArrayEquals(expected, actual);
    }
}
