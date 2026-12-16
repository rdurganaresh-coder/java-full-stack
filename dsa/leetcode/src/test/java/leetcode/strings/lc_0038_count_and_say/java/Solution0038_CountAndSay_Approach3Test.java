package leetcode.strings.lc_0038_count_and_say.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0038_CountAndSay_Approach3}.
 * Problem: Count and Say - https://leetcode.com/problems/count-and-say/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0038_CountAndSay_Approach3Test {

    private final Solution0038_CountAndSay_Approach3 solution = new Solution0038_CountAndSay_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 4
        // Output: "1211"
        int n = 4;
        String expected = "1211";

        String actual = solution.countAndSay(n);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 1
        // Output: "1"
        int n = 1;
        String expected = "1";

        String actual = solution.countAndSay(n);

        assertEquals(expected, actual);
    }
}
