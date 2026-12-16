package leetcode.strings.lc_2138_divide_a_string_into_groups_of_size_k.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2}.
 * Problem: Divide a String Into Groups of Size k - https://leetcode.com/problems/divide-a-string-into-groups-of-size-k/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2Test {

    private final Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2 solution = new Solution2138_DivideAStringIntoGroupsOfSizeK_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcdefghi", k = 3, fill = "x"
        // Output: ["abc","def","ghi"]
        String s = "abcdefghi";
        int k = 3;
        char fill = 'x';
        String[] expected = new String[]{"abc", "def", "ghi"};

        String[] actual = solution.divideString(s, k, fill);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdefghij", k = 3, fill = "x"
        // Output: ["abc","def","ghi","jxx"]
        String s = "abcdefghij";
        int k = 3;
        char fill = 'x';
        String[] expected = new String[]{"abc", "def", "ghi", "jxx"};

        String[] actual = solution.divideString(s, k, fill);

        assertArrayEquals(expected, actual);
    }
}
