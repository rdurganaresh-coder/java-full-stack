package leetcode.dp.lc_0960_delete_columns_to_make_sorted_iii.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0960_DeleteColumnsToMakeSortedIii_Approach2}.
 * Problem: Delete Columns to Make Sorted III - https://leetcode.com/problems/delete-columns-to-make-sorted-iii/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0960_DeleteColumnsToMakeSortedIii_Approach2Test {

    private final Solution0960_DeleteColumnsToMakeSortedIii_Approach2 solution = new Solution0960_DeleteColumnsToMakeSortedIii_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["babca","bbazb"]
        // Output: 3
        String[] strs = new String[]{"babca", "bbazb"};
        int expected = 3;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["edcba"]
        // Output: 4
        String[] strs = new String[]{"edcba"};
        int expected = 4;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  strs = ["ghi","def","abc"]
        // Output: 0
        String[] strs = new String[]{"ghi", "def", "abc"};
        int expected = 0;

        int actual = solution.minDeletionSize(strs);

        assertEquals(expected, actual);
    }
}
