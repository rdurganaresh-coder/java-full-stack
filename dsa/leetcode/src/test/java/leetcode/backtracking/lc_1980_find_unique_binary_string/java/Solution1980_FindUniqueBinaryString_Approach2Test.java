package leetcode.backtracking.lc_1980_find_unique_binary_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1980_FindUniqueBinaryString_Approach2}.
 * Problem: Find Unique Binary String - https://leetcode.com/problems/find-unique-binary-string/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1980_FindUniqueBinaryString_Approach2Test {

    private final Solution1980_FindUniqueBinaryString_Approach2 solution = new Solution1980_FindUniqueBinaryString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  nums = ["01","10"]
        // Output: "11"
        String[] nums = new String[]{"01", "10"};
        String expected = "11";

        String actual = solution.findDifferentBinaryString(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  nums = ["00","01"]
        // Output: "11"
        String[] nums = new String[]{"00", "01"};
        String expected = "11";

        String actual = solution.findDifferentBinaryString(nums);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  nums = ["111","011","001"]
        // Output: "101"
        String[] nums = new String[]{"111", "011", "001"};
        String expected = "101";

        String actual = solution.findDifferentBinaryString(nums);

        assertEquals(expected, actual);
    }
}
