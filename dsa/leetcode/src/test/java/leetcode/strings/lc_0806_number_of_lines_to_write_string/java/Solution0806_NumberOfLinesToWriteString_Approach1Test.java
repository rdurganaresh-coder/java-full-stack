package leetcode.strings.lc_0806_number_of_lines_to_write_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0806_NumberOfLinesToWriteString_Approach1}.
 * Problem: Number of Lines To Write String - https://leetcode.com/problems/number-of-lines-to-write-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0806_NumberOfLinesToWriteString_Approach1Test {

    private final Solution0806_NumberOfLinesToWriteString_Approach1 solution = new Solution0806_NumberOfLinesToWriteString_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  widths = [10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10], s = "abcdefghijklmnopqrstuvwxyz"
        // Output: [3,60]
        int[] widths = new int[]{10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        String S = "abcdefghijklmnopqrstuvwxyz";
        int[] expected = new int[]{3, 60};

        int[] actual = solution.numberOfLines(widths, S);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  widths = [4,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10,10], s = "bbbcccdddaaa"
        // Output: [2,4]
        int[] widths = new int[]{4, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10, 10};
        String S = "bbbcccdddaaa";
        int[] expected = new int[]{2, 4};

        int[] actual = solution.numberOfLines(widths, S);

        assertArrayEquals(expected, actual);
    }
}
