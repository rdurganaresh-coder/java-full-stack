package leetcode.strings.lc_2278_percentage_of_letter_in_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2278_PercentageOfLetterInString}.
 * Problem: Percentage of Letter in String - https://leetcode.com/problems/percentage-of-letter-in-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2278_PercentageOfLetterInStringTest {

    private final Solution2278_PercentageOfLetterInString solution = new Solution2278_PercentageOfLetterInString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "foobar", letter = "o"
        // Output: 33
        String s = "foobar";
        char letter = 'o';
        int expected = 33;

        int actual = solution.percentageLetter(s, letter);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "jjjj", letter = "k"
        // Output: 0
        String s = "jjjj";
        char letter = 'k';
        int expected = 0;

        int actual = solution.percentageLetter(s, letter);

        assertEquals(expected, actual);
    }
}
