package leetcode.two_pointers.lc_2953_count_complete_substrings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2953_CountCompleteSubstrings}.
 * Problem: Count Complete Substrings - https://leetcode.com/problems/count-complete-substrings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution2953_CountCompleteSubstringsTest {

    private final Solution2953_CountCompleteSubstrings solution = new Solution2953_CountCompleteSubstrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "igigee", k = 2
        // Output: 3
        String word = "igigee";
        int k = 2;
        int expected = 3;

        int actual = solution.countCompleteSubstrings(word, k);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "aaabbbccc", k = 3
        // Output: 6
        String word = "aaabbbccc";
        int k = 3;
        int expected = 6;

        int actual = solution.countCompleteSubstrings(word, k);

        assertEquals(expected, actual);
    }
}
