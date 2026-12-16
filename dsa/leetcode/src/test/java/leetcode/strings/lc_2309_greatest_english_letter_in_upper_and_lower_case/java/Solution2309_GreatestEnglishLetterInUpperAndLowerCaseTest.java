package leetcode.strings.lc_2309_greatest_english_letter_in_upper_and_lower_case.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2309_GreatestEnglishLetterInUpperAndLowerCase}.
 * Problem: Greatest English Letter in Upper and Lower Case - https://leetcode.com/problems/greatest-english-letter-in-upper-and-lower-case/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2309_GreatestEnglishLetterInUpperAndLowerCaseTest {

    private final Solution2309_GreatestEnglishLetterInUpperAndLowerCase solution = new Solution2309_GreatestEnglishLetterInUpperAndLowerCase();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "lEeTcOdE"
        // Output: "E"
        String s = "lEeTcOdE";
        String expected = "E";

        String actual = solution.greatestLetter(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "arRAzFif"
        // Output: "R"
        String s = "arRAzFif";
        String expected = "R";

        String actual = solution.greatestLetter(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "AbCdEfGhIjK"
        // Output: ""
        String s = "AbCdEfGhIjK";
        String expected = "";

        String actual = solution.greatestLetter(s);

        assertEquals(expected, actual);
    }
}
