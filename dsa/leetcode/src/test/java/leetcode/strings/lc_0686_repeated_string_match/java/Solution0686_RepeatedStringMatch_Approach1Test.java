package leetcode.strings.lc_0686_repeated_string_match.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0686_RepeatedStringMatch_Approach1}.
 * Problem: Repeated String Match - https://leetcode.com/problems/repeated-string-match/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0686_RepeatedStringMatch_Approach1Test {

    private final Solution0686_RepeatedStringMatch_Approach1 solution = new Solution0686_RepeatedStringMatch_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  a = "abcd", b = "cdabcdab"
        // Output: 3
        String A = "abcd";
        String B = "cdabcdab";
        int expected = 3;

        int actual = solution.repeatedStringMatch(A, B);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  a = "a", b = "aa"
        // Output: 2
        String A = "a";
        String B = "aa";
        int expected = 2;

        int actual = solution.repeatedStringMatch(A, B);

        assertEquals(expected, actual);
    }
}
