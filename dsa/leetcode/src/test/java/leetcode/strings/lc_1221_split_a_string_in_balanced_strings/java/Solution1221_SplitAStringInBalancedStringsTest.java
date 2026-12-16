package leetcode.strings.lc_1221_split_a_string_in_balanced_strings.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1221_SplitAStringInBalancedStrings}.
 * Problem: Split a String in Balanced Strings - https://leetcode.com/problems/split-a-string-in-balanced-strings/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1221_SplitAStringInBalancedStringsTest {

    private final Solution1221_SplitAStringInBalancedStrings solution = new Solution1221_SplitAStringInBalancedStrings();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "RLRRLLRLRL"
        // Output: 4
        String s = "RLRRLLRLRL";
        int expected = 4;

        int actual = solution.balancedStringSplit(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "RLRRRLLRLL"
        // Output: 2
        String s = "RLRRRLLRLL";
        int expected = 2;

        int actual = solution.balancedStringSplit(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "LLLLRRRR"
        // Output: 1
        String s = "LLLLRRRR";
        int expected = 1;

        int actual = solution.balancedStringSplit(s);

        assertEquals(expected, actual);
    }
}
