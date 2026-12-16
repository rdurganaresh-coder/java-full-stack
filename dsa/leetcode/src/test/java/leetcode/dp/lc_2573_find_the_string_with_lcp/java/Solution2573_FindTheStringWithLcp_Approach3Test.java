package leetcode.dp.lc_2573_find_the_string_with_lcp.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2573_FindTheStringWithLcp_Approach3}.
 * Problem: Find the String with LCP - https://leetcode.com/problems/find-the-string-with-lcp/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2573_FindTheStringWithLcp_Approach3Test {

    private final Solution2573_FindTheStringWithLcp_Approach3 solution = new Solution2573_FindTheStringWithLcp_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  lcp = [[4,0,2,0],[0,3,0,1],[2,0,2,0],[0,1,0,1]]
        // Output: "abab"
        int[][] lcp = new int[][]{{4, 0, 2, 0}, {0, 3, 0, 1}, {2, 0, 2, 0}, {0, 1, 0, 1}};
        String expected = "abab";

        String actual = solution.findTheString(lcp);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,1]]
        // Output: "aaaa"
        int[][] lcp = new int[][]{{4, 3, 2, 1}, {3, 3, 2, 1}, {2, 2, 2, 1}, {1, 1, 1, 1}};
        String expected = "aaaa";

        String actual = solution.findTheString(lcp);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  lcp = [[4,3,2,1],[3,3,2,1],[2,2,2,1],[1,1,1,3]]
        // Output: ""
        int[][] lcp = new int[][]{{4, 3, 2, 1}, {3, 3, 2, 1}, {2, 2, 2, 1}, {1, 1, 1, 3}};
        String expected = "";

        String actual = solution.findTheString(lcp);

        assertEquals(expected, actual);
    }
}
