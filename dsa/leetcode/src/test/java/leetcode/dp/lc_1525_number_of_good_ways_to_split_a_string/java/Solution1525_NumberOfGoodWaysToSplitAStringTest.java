package leetcode.dp.lc_1525_number_of_good_ways_to_split_a_string.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1525_NumberOfGoodWaysToSplitAString}.
 * Problem: Number of Good Ways to Split a String - https://leetcode.com/problems/number-of-good-ways-to-split-a-string/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1525_NumberOfGoodWaysToSplitAStringTest {

    private final Solution1525_NumberOfGoodWaysToSplitAString solution = new Solution1525_NumberOfGoodWaysToSplitAString();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "aacaba"
        // Output: 2
        String s = "aacaba";
        int expected = 2;

        int actual = solution.numSplits(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abcd"
        // Output: 1
        String s = "abcd";
        int expected = 1;

        int actual = solution.numSplits(s);

        assertEquals(expected, actual);
    }
}
