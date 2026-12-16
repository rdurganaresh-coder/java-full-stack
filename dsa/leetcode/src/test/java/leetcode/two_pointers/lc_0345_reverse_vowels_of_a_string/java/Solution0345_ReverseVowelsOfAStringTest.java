package leetcode.two_pointers.lc_0345_reverse_vowels_of_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0345_ReverseVowelsOfAString}.
 * Problem: Reverse Vowels of a String - https://leetcode.com/problems/reverse-vowels-of-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0345_ReverseVowelsOfAStringTest {

    private final Solution0345_ReverseVowelsOfAString solution = new Solution0345_ReverseVowelsOfAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "IceCreAm"
        // Output: "AceCreIm"
        String s = "IceCreAm";
        String expected = "AceCreIm";

        String actual = solution.reverseVowels(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "leetcode"
        // Output: "leotcede"
        String s = "leetcode";
        String expected = "leotcede";

        String actual = solution.reverseVowels(s);

        assertEquals(expected, actual);
    }
}
