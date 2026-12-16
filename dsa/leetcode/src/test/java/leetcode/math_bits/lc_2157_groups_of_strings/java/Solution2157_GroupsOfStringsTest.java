package leetcode.math_bits.lc_2157_groups_of_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2157_GroupsOfStrings}.
 * Problem: Groups of Strings - https://leetcode.com/problems/groups-of-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2157_GroupsOfStringsTest {

    private final Solution2157_GroupsOfStrings solution = new Solution2157_GroupsOfStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["a","b","ab","cde"]
        // Output: [2,3]
        String[] words = new String[]{"a", "b", "ab", "cde"};
        int[] expected = new int[]{2, 3};

        int[] actual = solution.groupStrings(words);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","ab","abc"]
        // Output: [1,3]
        String[] words = new String[]{"a", "ab", "abc"};
        int[] expected = new int[]{1, 3};

        int[] actual = solution.groupStrings(words);

        assertArrayEquals(expected, actual);
    }
}
