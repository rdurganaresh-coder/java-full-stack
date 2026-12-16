package leetcode.strings.lc_1370_increasing_decreasing_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1370_IncreasingDecreasingString}.
 * Problem: Increasing Decreasing String - https://leetcode.com/problems/increasing-decreasing-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution1370_IncreasingDecreasingStringTest {

    private final Solution1370_IncreasingDecreasingString solution = new Solution1370_IncreasingDecreasingString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aaaabbbbcccc"
        // Output: "abccbaabccba"
        String s = "aaaabbbbcccc";
        String expected = "abccbaabccba";

        String actual = solution.sortString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "rat"
        // Output: "art"
        String s = "rat";
        String expected = "art";

        String actual = solution.sortString(s);

        assertEquals(expected, actual);
    }
}
