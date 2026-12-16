package leetcode.dp.lc_0943_find_the_shortest_superstring.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution0943_FindTheShortestSuperstring}.
 * Problem: Find the Shortest Superstring - https://leetcode.com/problems/find-the-shortest-superstring/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution0943_FindTheShortestSuperstringTest {

    private final Solution0943_FindTheShortestSuperstring solution = new Solution0943_FindTheShortestSuperstring();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  words = ["alex","loves","leetcode"]
        // Output: "alexlovesleetcode"
        String[] A = new String[]{"alex", "loves", "leetcode"};
        String expected = "alexlovesleetcode";

        String actual = solution.shortestSuperstring(A);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  words = ["catg","ctaagt","gcta","ttca","atgcatc"]
        // Output: "gctaagttcatgcatc"
        String[] A = new String[]{"catg", "ctaagt", "gcta", "ttca", "atgcatc"};
        String expected = "gctaagttcatgcatc";

        String actual = solution.shortestSuperstring(A);

        assertEquals(expected, actual);
    }
}
