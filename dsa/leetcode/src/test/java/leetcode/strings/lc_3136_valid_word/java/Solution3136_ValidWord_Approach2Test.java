package leetcode.strings.lc_3136_valid_word.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3136_ValidWord_Approach2}.
 * Problem: Valid Word - https://leetcode.com/problems/valid-word/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3136_ValidWord_Approach2Test {

    private final Solution3136_ValidWord_Approach2 solution = new Solution3136_ValidWord_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  word = "234Adas"
        // Output: true
        String word = "234Adas";
        boolean expected = true;

        boolean actual = solution.isValid(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  word = "b3"
        // Output: false
        String word = "b3";
        boolean expected = false;

        boolean actual = solution.isValid(word);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  word = "a3$e"
        // Output: false
        String word = "a3$e";
        boolean expected = false;

        boolean actual = solution.isValid(word);

        assertEquals(expected, actual);
    }
}
