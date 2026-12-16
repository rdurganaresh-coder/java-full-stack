package leetcode.strings.lc_3324_find_the_sequence_of_strings_appeared_on_the_screen.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen}.
 * Problem: Find the Sequence of Strings Appeared on the Screen - https://leetcode.com/problems/find-the-sequence-of-strings-appeared-on-the-screen/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3324_FindTheSequenceOfStringsAppearedOnTheScreenTest {

    private final Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen solution = new Solution3324_FindTheSequenceOfStringsAppearedOnTheScreen();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  target = "abc"
        // Output: ["a","aa","ab","aba","abb","abc"]
        String target = "abc";
        List<String> expected = List.of("a", "aa", "ab", "aba", "abb", "abc");

        List<String> actual = solution.stringSequence(target);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  target = "he"
        // Output: ["a","b","c","d","e","f","g","h","ha","hb","hc","hd","he"]
        String target = "he";
        List<String> expected = List.of("a", "b", "c", "d", "e", "f", "g", "h", "ha", "hb", "hc", "hd", "he");

        List<String> actual = solution.stringSequence(target);

        assertEquals(expected, actual);
    }
}
