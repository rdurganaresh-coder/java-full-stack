package leetcode.strings.lc_1446_consecutive_characters.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1446_ConsecutiveCharacters_Approach1}.
 * Problem: Consecutive Characters - https://leetcode.com/problems/consecutive-characters/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1446_ConsecutiveCharacters_Approach1Test {

    private final Solution1446_ConsecutiveCharacters_Approach1 solution = new Solution1446_ConsecutiveCharacters_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "leetcode"
        // Output: 2
        String s = "leetcode";
        int expected = 2;

        int actual = solution.maxPower(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abbcccddddeeeeedcba"
        // Output: 5
        String s = "abbcccddddeeeeedcba";
        int expected = 5;

        int actual = solution.maxPower(s);

        assertEquals(expected, actual);
    }
}
