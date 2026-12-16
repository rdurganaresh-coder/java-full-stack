package leetcode.dp.lc_0115_distinct_subsequences.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0115_DistinctSubsequences_Approach2}.
 * Problem: Distinct Subsequences - https://leetcode.com/problems/distinct-subsequences/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution0115_DistinctSubsequences_Approach2Test {

    private final Solution0115_DistinctSubsequences_Approach2 solution = new Solution0115_DistinctSubsequences_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "rabbbit", t = "rabbit"
        // Output: 3
        String s = "rabbbit";
        String t = "rabbit";
        int expected = 3;

        int actual = solution.numDistinct(s, t);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "babgbag", t = "bag"
        // Output: 5
        String s = "babgbag";
        String t = "bag";
        int expected = 5;

        int actual = solution.numDistinct(s, t);

        assertEquals(expected, actual);
    }
}
