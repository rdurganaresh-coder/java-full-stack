package leetcode.dp.lc_1092_shortest_common_supersequence.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1092_ShortestCommonSupersequence_Approach2}.
 * Problem: Shortest Common Supersequence - https://leetcode.com/problems/shortest-common-supersequence/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution1092_ShortestCommonSupersequence_Approach2Test {

    private final Solution1092_ShortestCommonSupersequence_Approach2 solution = new Solution1092_ShortestCommonSupersequence_Approach2();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  str1 = "abac", str2 = "cab"
        // Output: "cabac"
        String str1 = "abac";
        String str2 = "cab";
        String expected = "cabac";

        String actual = solution.shortestCommonSupersequence(str1, str2);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  str1 = "aaaaaaaa", str2 = "aaaaaaaa"
        // Output: "aaaaaaaa"
        String str1 = "aaaaaaaa";
        String str2 = "aaaaaaaa";
        String expected = "aaaaaaaa";

        String actual = solution.shortestCommonSupersequence(str1, str2);

        assertEquals(expected, actual);
    }
}
