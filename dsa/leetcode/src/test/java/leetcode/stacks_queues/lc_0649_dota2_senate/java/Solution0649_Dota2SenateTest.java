package leetcode.stacks_queues.lc_0649_dota2_senate.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0649_Dota2Senate}.
 * Problem: Dota2 Senate - https://leetcode.com/problems/dota2-senate/
 *
 * Test cases are generated from the examples in the problem statement.
 */
@Disabled("Starter template only - implement the solution, then remove this annotation")
class Solution0649_Dota2SenateTest {

    private final Solution0649_Dota2Senate solution = new Solution0649_Dota2Senate();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  senate = "RD"
        // Output: "Radiant"
        String senate = "RD";
        String expected = "Radiant";

        String actual = solution.predictPartyVictory(senate);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  senate = "RDD"
        // Output: "Dire"
        String senate = "RDD";
        String expected = "Dire";

        String actual = solution.predictPartyVictory(senate);

        assertEquals(expected, actual);
    }
}
