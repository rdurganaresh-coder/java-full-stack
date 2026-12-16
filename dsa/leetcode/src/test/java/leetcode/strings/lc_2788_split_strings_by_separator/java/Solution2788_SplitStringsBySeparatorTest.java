package leetcode.strings.lc_2788_split_strings_by_separator.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2788_SplitStringsBySeparator}.
 * Problem: Split Strings by Separator - https://leetcode.com/problems/split-strings-by-separator/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2788_SplitStringsBySeparatorTest {

    private final Solution2788_SplitStringsBySeparator solution = new Solution2788_SplitStringsBySeparator();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["one.two.three","four.five","six"], separator = "."
        // Output: ["one","two","three","four","five","six"]
        List<String> words = new ArrayList<>(List.of("one.two.three", "four.five", "six"));
        char separator = '.';
        List<String> expected = List.of("one", "two", "three", "four", "five", "six");

        List<String> actual = solution.splitWordsBySeparator(words, separator);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["$easy$","$problem$"], separator = "$"
        // Output: ["easy","problem"]
        List<String> words = new ArrayList<>(List.of("$easy$", "$problem$"));
        char separator = '$';
        List<String> expected = List.of("easy", "problem");

        List<String> actual = solution.splitWordsBySeparator(words, separator);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["|||"], separator = "|"
        // Output: []
        List<String> words = new ArrayList<>(List.of("|||"));
        char separator = '|';
        List<String> expected = List.of();

        List<String> actual = solution.splitWordsBySeparator(words, separator);

        assertEquals(expected, actual);
    }
}
