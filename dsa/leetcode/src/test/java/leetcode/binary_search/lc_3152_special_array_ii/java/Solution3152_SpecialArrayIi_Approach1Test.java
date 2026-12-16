package leetcode.binary_search.lc_3152_special_array_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3152_SpecialArrayIi_Approach1}.
 * Problem: Special Array II - https://leetcode.com/problems/special-array-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3152_SpecialArrayIi_Approach1Test {

    private final Solution3152_SpecialArrayIi_Approach1 solution = new Solution3152_SpecialArrayIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = [3,4,1,2,6], queries = [[0,4]]
        // Output: [false]
        int[] nums = new int[]{3, 4, 1, 2, 6};
        int[][] queries = new int[][]{{0, 4}};
        boolean[] expected = new boolean[]{false};

        boolean[] actual = solution.isArraySpecial(nums, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = [4,3,1,6], queries = [[0,2],[2,3]]
        // Output: [false,true]
        int[] nums = new int[]{4, 3, 1, 6};
        int[][] queries = new int[][]{{0, 2}, {2, 3}};
        boolean[] expected = new boolean[]{false, true};

        boolean[] actual = solution.isArraySpecial(nums, queries);

        assertArrayEquals(expected, actual);
    }
}
