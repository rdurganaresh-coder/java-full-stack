package leetcode.strings.lc_2468_split_message_based_on_limit.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2468_SplitMessageBasedOnLimit}.
 * Problem: Split Message Based on Limit - https://leetcode.com/problems/split-message-based-on-limit/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2468_SplitMessageBasedOnLimitTest {

    private final Solution2468_SplitMessageBasedOnLimit solution = new Solution2468_SplitMessageBasedOnLimit();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  message = "this is really a very awesome message", limit = 9
        // Output: ["thi<1/14>","s i<2/14>","s r<3/14>","eal<4/14>","ly <5/14>","a v<6/14>","ery<7/14>"," aw<8/14>","eso<9/14>","me<10/14>"," m<11/14>","es<12/14>","sa<13/14>","ge<14/14>"]
        String message = "this is really a very awesome message";
        int limit = 9;
        String[] expected = new String[]{"thi<1/14>", "s i<2/14>", "s r<3/14>", "eal<4/14>", "ly <5/14>", "a v<6/14>", "ery<7/14>", " aw<8/14>", "eso<9/14>", "me<10/14>", " m<11/14>", "es<12/14>", "sa<13/14>", "ge<14/14>"};

        String[] actual = solution.splitMessage(message, limit);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  message = "short message", limit = 15
        // Output: ["short mess<1/2>","age<2/2>"]
        String message = "short message";
        int limit = 15;
        String[] expected = new String[]{"short mess<1/2>", "age<2/2>"};

        String[] actual = solution.splitMessage(message, limit);

        assertArrayEquals(expected, actual);
    }
}
