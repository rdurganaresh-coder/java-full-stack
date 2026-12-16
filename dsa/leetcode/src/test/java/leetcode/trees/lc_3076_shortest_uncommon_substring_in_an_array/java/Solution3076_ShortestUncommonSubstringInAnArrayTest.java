package leetcode.trees.lc_3076_shortest_uncommon_substring_in_an_array.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3076_ShortestUncommonSubstringInAnArray}.
 * Problem: Shortest Uncommon Substring in an Array - https://leetcode.com/problems/shortest-uncommon-substring-in-an-array/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution3076_ShortestUncommonSubstringInAnArrayTest {

    private final Solution3076_ShortestUncommonSubstringInAnArray solution = new Solution3076_ShortestUncommonSubstringInAnArray();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  arr = ["cab","ad","bad","c"]
        // Output: ["ab","","ba",""]
        String[] arr = new String[]{"cab", "ad", "bad", "c"};
        String[] expected = new String[]{"ab", "", "ba", ""};

        String[] actual = solution.shortestSubstrings(arr);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  arr = ["abc","bcd","abcd"]
        // Output: ["","","abcd"]
        String[] arr = new String[]{"abc", "bcd", "abcd"};
        String[] expected = new String[]{"", "", "abcd"};

        String[] actual = solution.shortestSubstrings(arr);

        assertArrayEquals(expected, actual);
    }
}
