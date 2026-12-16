package leetcode.strings.lc_2785_sort_vowels_in_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2785_SortVowelsInAString_Approach2}.
 * Problem: Sort Vowels in a String - https://leetcode.com/problems/sort-vowels-in-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2785_SortVowelsInAString_Approach2Test {

    private final Solution2785_SortVowelsInAString_Approach2 solution = new Solution2785_SortVowelsInAString_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "lEetcOde"
        // Output: "lEOtcede"
        String s = "lEetcOde";
        String expected = "lEOtcede";

        String actual = solution.sortVowels(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "lYmpH"
        // Output: "lYmpH"
        String s = "lYmpH";
        String expected = "lYmpH";

        String actual = solution.sortVowels(s);

        assertEquals(expected, actual);
    }
}
