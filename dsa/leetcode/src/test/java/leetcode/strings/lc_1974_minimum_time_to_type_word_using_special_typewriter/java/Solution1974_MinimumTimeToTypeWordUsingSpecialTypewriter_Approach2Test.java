package leetcode.strings.lc_1974_minimum_time_to_type_word_using_special_typewriter.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2}.
 * Problem: Minimum Time to Type Word Using Special Typewriter - https://leetcode.com/problems/minimum-time-to-type-word-using-special-typewriter/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2Test {

    private final Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2 solution = new Solution1974_MinimumTimeToTypeWordUsingSpecialTypewriter_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "abc"
        // Output: 5
        String word = "abc";
        int expected = 5;

        int actual = solution.minTimeToType(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "bza"
        // Output: 7
        String word = "bza";
        int expected = 7;

        int actual = solution.minTimeToType(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "zjpc"
        // Output: 34
        String word = "zjpc";
        int expected = 34;

        int actual = solution.minTimeToType(word);

        assertEquals(expected, actual);
    }
}
