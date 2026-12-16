package leetcode.math_bits.lc_2564_substring_xor_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2564_SubstringXorQueries}.
 * Problem: Substring XOR Queries - https://leetcode.com/problems/substring-xor-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 * NOTE: the problem accepts several valid answers - adjust assertions if a correct solution fails an example.
 */
class Solution2564_SubstringXorQueriesTest {

    private final Solution2564_SubstringXorQueries solution = new Solution2564_SubstringXorQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "101101", queries = [[0,5],[1,2]]
        // Output: [[0,2],[2,3]]
        String s = "101101";
        int[][] queries = new int[][]{{0, 5}, {1, 2}};
        List<List<Integer>> expected = List.of(List.of(0, 2), List.of(2, 3));

        List<List<Integer>> actual = solution.substringXorQueries(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "0101", queries = [[12,8]]
        // Output: [[-1,-1]]
        String s = "0101";
        int[][] queries = new int[][]{{12, 8}};
        List<List<Integer>> expected = List.of(List.of(-1, -1));

        List<List<Integer>> actual = solution.substringXorQueries(s, queries);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "1", queries = [[4,5]]
        // Output: [[0,0]]
        String s = "1";
        int[][] queries = new int[][]{{4, 5}};
        List<List<Integer>> expected = List.of(List.of(0, 0));

        List<List<Integer>> actual = solution.substringXorQueries(s, queries);

        assertEquals(expected, actual);
    }
}
