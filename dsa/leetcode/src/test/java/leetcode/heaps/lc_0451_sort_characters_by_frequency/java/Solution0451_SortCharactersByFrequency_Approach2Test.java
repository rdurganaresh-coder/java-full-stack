package leetcode.heaps.lc_0451_sort_characters_by_frequency.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0451_SortCharactersByFrequency_Approach2}.
 * Problem: Sort Characters By Frequency - https://leetcode.com/problems/sort-characters-by-frequency/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0451_SortCharactersByFrequency_Approach2Test {

    private final Solution0451_SortCharactersByFrequency_Approach2 solution = new Solution0451_SortCharactersByFrequency_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "tree"
        // Output: "eert"
        String s = "tree";
        String expected = "eert";

        String actual = solution.frequencySort(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "cccaaa"
        // Output: "aaaccc"
        String s = "cccaaa";
        String expected = "aaaccc";

        String actual = solution.frequencySort(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "Aabb"
        // Output: "bbAa"
        String s = "Aabb";
        String expected = "bbAa";

        String actual = solution.frequencySort(s);

        assertEquals(expected, actual);
    }
}
