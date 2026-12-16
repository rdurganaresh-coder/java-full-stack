package leetcode.strings.lc_0058_length_of_last_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0058_LengthOfLastWord_Approach2}.
 * Problem: Length of Last Word - https://leetcode.com/problems/length-of-last-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0058_LengthOfLastWord_Approach2Test {

    private final Solution0058_LengthOfLastWord_Approach2 solution = new Solution0058_LengthOfLastWord_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "Hello World"
        // Output: 5
        String s = "Hello World";
        int expected = 5;

        int actual = solution.lengthOfLastWord(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "   fly me   to   the moon  "
        // Output: 4
        String s = "   fly me   to   the moon  ";
        int expected = 4;

        int actual = solution.lengthOfLastWord(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "luffy is still joyboy"
        // Output: 6
        String s = "luffy is still joyboy";
        int expected = 6;

        int actual = solution.lengthOfLastWord(s);

        assertEquals(expected, actual);
    }
}
