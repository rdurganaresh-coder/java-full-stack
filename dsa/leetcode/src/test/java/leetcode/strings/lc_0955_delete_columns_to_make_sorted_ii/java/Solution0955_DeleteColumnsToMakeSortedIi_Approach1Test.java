package leetcode.strings.lc_0955_delete_columns_to_make_sorted_ii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0955_DeleteColumnsToMakeSortedIi_Approach1}.
 * Problem: Delete Columns to Make Sorted II - https://leetcode.com/problems/delete-columns-to-make-sorted-ii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0955_DeleteColumnsToMakeSortedIi_Approach1Test {

    private final Solution0955_DeleteColumnsToMakeSortedIi_Approach1 solution = new Solution0955_DeleteColumnsToMakeSortedIi_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["ca","bb","ac"]
        // Output: 1
        String[] strs = new String[]{"ca", "bb", "ac"};
        int expected = 1;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["xc","yb","za"]
        // Output: 0
        String[] strs = new String[]{"xc", "yb", "za"};
        int expected = 0;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  strs = ["zyx","wvu","tsr"]
        // Output: 3
        String[] strs = new String[]{"zyx", "wvu", "tsr"};
        int expected = 3;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }
}
