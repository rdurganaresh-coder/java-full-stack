package leetcode.strings.lc_2810_faulty_keyboard.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2810_FaultyKeyboard}.
 * Problem: Faulty Keyboard - https://leetcode.com/problems/faulty-keyboard/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2810_FaultyKeyboardTest {

    private final Solution2810_FaultyKeyboard solution = new Solution2810_FaultyKeyboard();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "string"
        // Output: "rtsng"
        String s = "string";
        String expected = "rtsng";

        String actual = solution.finalString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "poiinter"
        // Output: "ponter"
        String s = "poiinter";
        String expected = "ponter";

        String actual = solution.finalString(s);

        assertEquals(expected, actual);
    }
}
