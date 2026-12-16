package leetcode.strings.lc_0383_ransom_note.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0383_RansomNote}.
 * Problem: Ransom Note - https://leetcode.com/problems/ransom-note/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0383_RansomNoteTest {

    private final Solution0383_RansomNote solution = new Solution0383_RansomNote();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  ransomNote = "a", magazine = "b"
        // Output: false
        String ransomNote = "a";
        String magazine = "b";
        boolean expected = false;

        boolean actual = solution.canConstruct(ransomNote, magazine);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  ransomNote = "aa", magazine = "ab"
        // Output: false
        String ransomNote = "aa";
        String magazine = "ab";
        boolean expected = false;

        boolean actual = solution.canConstruct(ransomNote, magazine);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  ransomNote = "aa", magazine = "aab"
        // Output: true
        String ransomNote = "aa";
        String magazine = "aab";
        boolean expected = true;

        boolean actual = solution.canConstruct(ransomNote, magazine);

        assertEquals(expected, actual);
    }
}
