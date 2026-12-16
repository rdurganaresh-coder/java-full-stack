package leetcode.stacks_queues.lc_3561_resulting_string_after_adjacent_removals.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution3561_ResultingStringAfterAdjacentRemovals_Approach3}.
 * Problem: Resulting String After Adjacent Removals - https://leetcode.com/problems/resulting-string-after-adjacent-removals/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution3561_ResultingStringAfterAdjacentRemovals_Approach3Test {

    private final Solution3561_ResultingStringAfterAdjacentRemovals_Approach3 solution = new Solution3561_ResultingStringAfterAdjacentRemovals_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abc"
        // Output: "c"
        String s = "abc";
        String expected = "c";

        String actual = solution.resultingString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "adcb"
        // Output: ""
        String s = "adcb";
        String expected = "";

        String actual = solution.resultingString(s);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "zadb"
        // Output: "db"
        String s = "zadb";
        String expected = "db";

        String actual = solution.resultingString(s);

        assertEquals(expected, actual);
    }
}
