package leetcode.two_pointers.lc_0028_find_the_index_of_the_first_occurrence_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3}.
 * Problem: Find the Index of the First Occurrence in a String - https://leetcode.com/problems/find-the-index-of-the-first-occurrence-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3Test {

    private final Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3 solution = new Solution0028_FindTheIndexOfTheFirstOccurrenceInAString_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  haystack = "sadbutsad", needle = "sad"
        // Output: 0
        String haystack = "sadbutsad";
        String needle = "sad";
        int expected = 0;

        int actual = solution.strStr(haystack, needle);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  haystack = "leetcode", needle = "leeto"
        // Output: -1
        String haystack = "leetcode";
        String needle = "leeto";
        int expected = -1;

        int actual = solution.strStr(haystack, needle);

        assertEquals(expected, actual);
    }
}
