package leetcode.strings.lc_1202_smallest_string_with_swaps.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1202_SmallestStringWithSwaps_Approach1}.
 * Problem: Smallest String With Swaps - https://leetcode.com/problems/smallest-string-with-swaps/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1202_SmallestStringWithSwaps_Approach1Test {

    private final Solution1202_SmallestStringWithSwaps_Approach1 solution = new Solution1202_SmallestStringWithSwaps_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "dcab", pairs = [[0,3],[1,2]]
        // Output: "bacd"
        String s = "dcab";
        List<List<Integer>> pairs = new ArrayList<>(List.of(List.of(0, 3), List.of(1, 2)));
        String expected = "bacd";

        String actual = solution.smallestStringWithSwaps(s, pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "dcab", pairs = [[0,3],[1,2],[0,2]]
        // Output: "abcd"
        String s = "dcab";
        List<List<Integer>> pairs = new ArrayList<>(List.of(List.of(0, 3), List.of(1, 2), List.of(0, 2)));
        String expected = "abcd";

        String actual = solution.smallestStringWithSwaps(s, pairs);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "cba", pairs = [[0,1],[1,2]]
        // Output: "abc"
        String s = "cba";
        List<List<Integer>> pairs = new ArrayList<>(List.of(List.of(0, 1), List.of(1, 2)));
        String expected = "abc";

        String actual = solution.smallestStringWithSwaps(s, pairs);

        assertEquals(expected, actual);
    }
}
