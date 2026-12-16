package leetcode.math_bits.lc_2351_first_letter_to_appear_twice.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2351_FirstLetterToAppearTwice}.
 * Problem: First Letter to Appear Twice - https://leetcode.com/problems/first-letter-to-appear-twice/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2351_FirstLetterToAppearTwiceTest {

    private final Solution2351_FirstLetterToAppearTwice solution = new Solution2351_FirstLetterToAppearTwice();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abccbaacz"
        // Output: "c"
        String s = "abccbaacz";
        char expected = 'c';

        char actual = solution.repeatedCharacter(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcdd"
        // Output: "d"
        String s = "abcdd";
        char expected = 'd';

        char actual = solution.repeatedCharacter(s);

        assertEquals(expected, actual);
    }
}
