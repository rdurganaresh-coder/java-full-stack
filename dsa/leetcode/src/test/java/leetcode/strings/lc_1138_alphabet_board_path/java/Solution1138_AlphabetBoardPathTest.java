package leetcode.strings.lc_1138_alphabet_board_path.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1138_AlphabetBoardPath}.
 * Problem: Alphabet Board Path - https://leetcode.com/problems/alphabet-board-path/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1138_AlphabetBoardPathTest {

    private final Solution1138_AlphabetBoardPath solution = new Solution1138_AlphabetBoardPath();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = "leet"
        // Output: "DDR!UURRR!!DDD!"
        String target = "leet";
        String expected = "DDR!UURRR!!DDD!";

        String actual = solution.alphabetBoardPath(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = "code"
        // Output: "RR!DDRR!UUL!R!"
        String target = "code";
        String expected = "RR!DDRR!UUL!R!";

        String actual = solution.alphabetBoardPath(target);

        assertEquals(expected, actual);
    }
}
