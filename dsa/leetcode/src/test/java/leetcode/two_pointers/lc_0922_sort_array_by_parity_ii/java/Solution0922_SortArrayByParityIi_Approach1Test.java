package leetcode.two_pointers.lc_0922_sort_array_by_parity_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0922_SortArrayByParityIi_Approach1}.
 * Problem: Sort Array By Parity II - https://leetcode.com/problems/sort-array-by-parity-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0922_SortArrayByParityIi_Approach1Test {

    private final Solution0922_SortArrayByParityIi_Approach1 solution = new Solution0922_SortArrayByParityIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [4,2,5,7]
        // Output: [4,5,2,7]
        int[] nums = new int[]{4, 2, 5, 7};
        int[] expected = new int[]{4, 5, 2, 7};

        int[] actual = solution.sortArrayByParityII(nums);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [2,3]
        // Output: [2,3]
        int[] nums = new int[]{2, 3};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.sortArrayByParityII(nums);

        assertArrayEquals(expected, actual);
    }
}
