package leetcode.dp.lc_0828_count_unique_characters_of_all_substrings_of_a_given_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString}.
 * Problem: Count Unique Characters of All Substrings of a Given String - https://leetcode.com/problems/count-unique-characters-of-all-substrings-of-a-given-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenStringTest {

    private final Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString solution = new Solution0828_CountUniqueCharactersOfAllSubstringsOfAGivenString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "ABC"
        // Output: 10
        String s = "ABC";
        int expected = 10;

        int actual = solution.uniqueLetterString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "ABA"
        // Output: 8
        String s = "ABA";
        int expected = 8;

        int actual = solution.uniqueLetterString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "LEETCODE"
        // Output: 92
        String s = "LEETCODE";
        int expected = 92;

        int actual = solution.uniqueLetterString(s);

        assertEquals(expected, actual);
    }
}
