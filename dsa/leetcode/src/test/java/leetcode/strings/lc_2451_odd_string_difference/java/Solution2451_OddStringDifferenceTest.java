package leetcode.strings.lc_2451_odd_string_difference.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2451_OddStringDifference}.
 * Problem: Odd String Difference - https://leetcode.com/problems/odd-string-difference/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2451_OddStringDifferenceTest {

    private final Solution2451_OddStringDifference solution = new Solution2451_OddStringDifference();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["adc","wzy","abc"]
        // Output: "abc"
        String[] words = new String[]{"adc", "wzy", "abc"};
        String expected = "abc";

        String actual = solution.oddString(words);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["aaa","bob","ccc","ddd"]
        // Output: "bob"
        String[] words = new String[]{"aaa", "bob", "ccc", "ddd"};
        String expected = "bob";

        String actual = solution.oddString(words);

        assertEquals(expected, actual);
    }
}
