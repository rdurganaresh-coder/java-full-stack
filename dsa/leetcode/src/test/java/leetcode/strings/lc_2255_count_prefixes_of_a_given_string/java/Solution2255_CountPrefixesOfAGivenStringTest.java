package leetcode.strings.lc_2255_count_prefixes_of_a_given_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2255_CountPrefixesOfAGivenString}.
 * Problem: Count Prefixes of a Given String - https://leetcode.com/problems/count-prefixes-of-a-given-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2255_CountPrefixesOfAGivenStringTest {

    private final Solution2255_CountPrefixesOfAGivenString solution = new Solution2255_CountPrefixesOfAGivenString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["a","b","c","ab","bc","abc"], s = "abc"
        // Output: 3
        String[] words = new String[]{"a", "b", "c", "ab", "bc", "abc"};
        String s = "abc";
        int expected = 3;

        int actual = solution.countPrefixes(words, s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["a","a"], s = "aa"
        // Output: 2
        String[] words = new String[]{"a", "a"};
        String s = "aa";
        int expected = 2;

        int actual = solution.countPrefixes(words, s);

        assertEquals(expected, actual);
    }
}
