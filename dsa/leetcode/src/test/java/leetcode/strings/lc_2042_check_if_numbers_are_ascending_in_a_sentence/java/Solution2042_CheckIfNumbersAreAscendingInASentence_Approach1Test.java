package leetcode.strings.lc_2042_check_if_numbers_are_ascending_in_a_sentence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1}.
 * Problem: Check if Numbers Are Ascending in a Sentence - https://leetcode.com/problems/check-if-numbers-are-ascending-in-a-sentence/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1Test {

    private final Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1 solution = new Solution2042_CheckIfNumbersAreAscendingInASentence_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "1 box has 3 blue 4 red 6 green and 12 yellow marbles"
        // Output: true
        String s = "1 box has 3 blue 4 red 6 green and 12 yellow marbles";
        boolean expected = true;

        boolean actual = solution.areNumbersAscending(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "hello world 5 x 5"
        // Output: false
        String s = "hello world 5 x 5";
        boolean expected = false;

        boolean actual = solution.areNumbersAscending(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "sunset is at 7 51 pm overnight lows will be in the low 50 and 60 s"
        // Output: false
        String s = "sunset is at 7 51 pm overnight lows will be in the low 50 and 60 s";
        boolean expected = false;

        boolean actual = solution.areNumbersAscending(s);

        assertEquals(expected, actual);
    }
}
