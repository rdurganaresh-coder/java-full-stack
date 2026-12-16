package leetcode.strings.lc_0944_delete_columns_to_make_sorted.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0944_DeleteColumnsToMakeSorted_Approach1}.
 * Problem: Delete Columns to Make Sorted - https://leetcode.com/problems/delete-columns-to-make-sorted/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0944_DeleteColumnsToMakeSorted_Approach1Test {

    private final Solution0944_DeleteColumnsToMakeSorted_Approach1 solution = new Solution0944_DeleteColumnsToMakeSorted_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  strs = ["cba","daf","ghi"]
        // Output: 1
        String[] s = new String[]{"cba", "daf", "ghi"};
        int expected = 1;

        int actual = solution.minDeletionSize(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  strs = ["a","b"]
        // Output: 0
        String[] s = new String[]{"a", "b"};
        int expected = 0;

        int actual = solution.minDeletionSize(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  strs = ["zyx","wvu","tsr"]
        // Output: 3
        String[] s = new String[]{"zyx", "wvu", "tsr"};
        int expected = 3;

        int actual = solution.minDeletionSize(s);

        assertEquals(expected, actual);
    }
}
