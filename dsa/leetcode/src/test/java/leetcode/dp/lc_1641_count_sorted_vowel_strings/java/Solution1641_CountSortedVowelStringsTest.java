package leetcode.dp.lc_1641_count_sorted_vowel_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1641_CountSortedVowelStrings}.
 * Problem: Count Sorted Vowel Strings - https://leetcode.com/problems/count-sorted-vowel-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1641_CountSortedVowelStringsTest {

    private final Solution1641_CountSortedVowelStrings solution = new Solution1641_CountSortedVowelStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 1
        // Output: 5
        int n = 1;
        int expected = 5;

        int actual = solution.countVowelStrings(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 2
        // Output: 15
        int n = 2;
        int expected = 15;

        int actual = solution.countVowelStrings(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 33
        // Output: 66045
        int n = 33;
        int expected = 66045;

        int actual = solution.countVowelStrings(n);

        assertEquals(expected, actual);
    }
}
