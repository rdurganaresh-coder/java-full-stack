package leetcode.strings.lc_0500_keyboard_row.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0500_KeyboardRow}.
 * Problem: Keyboard Row - https://leetcode.com/problems/keyboard-row/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0500_KeyboardRowTest {

    private final Solution0500_KeyboardRow solution = new Solution0500_KeyboardRow();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["Hello","Alaska","Dad","Peace"]
        // Output: ["Alaska","Dad"]
        String[] words = new String[]{"Hello", "Alaska", "Dad", "Peace"};
        String[] expected = new String[]{"Alaska", "Dad"};

        String[] actual = solution.findWords(words);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["omk"]
        // Output: []
        String[] words = new String[]{"omk"};
        String[] expected = new String[]{};

        String[] actual = solution.findWords(words);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  words = ["adsdf","sfd"]
        // Output: ["adsdf","sfd"]
        String[] words = new String[]{"adsdf", "sfd"};
        String[] expected = new String[]{"adsdf", "sfd"};

        String[] actual = solution.findWords(words);

        assertArrayEquals(expected, actual);
    }
}
