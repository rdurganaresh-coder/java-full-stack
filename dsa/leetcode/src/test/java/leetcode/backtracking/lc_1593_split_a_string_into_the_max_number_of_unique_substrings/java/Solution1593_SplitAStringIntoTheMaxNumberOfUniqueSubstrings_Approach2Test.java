package leetcode.backtracking.lc_1593_split_a_string_into_the_max_number_of_unique_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2}.
 * Problem: Split a String Into the Max Number of Unique Substrings - https://leetcode.com/problems/split-a-string-into-the-max-number-of-unique-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2Test {

    private final Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2 solution = new Solution1593_SplitAStringIntoTheMaxNumberOfUniqueSubstrings_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ababccc"
        // Output: 5
        String s = "ababccc";
        int expected = 5;

        int actual = solution.maxUniqueSplit(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "aba"
        // Output: 2
        String s = "aba";
        int expected = 2;

        int actual = solution.maxUniqueSplit(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "aa"
        // Output: 1
        String s = "aa";
        int expected = 1;

        int actual = solution.maxUniqueSplit(s);

        assertEquals(expected, actual);
    }
}
