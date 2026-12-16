package leetcode.strings.lc_2983_palindrome_rearrangement_queries.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2983_PalindromeRearrangementQueries}.
 * Problem: Palindrome Rearrangement Queries - https://leetcode.com/problems/palindrome-rearrangement-queries/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2983_PalindromeRearrangementQueriesTest {

    private final Solution2983_PalindromeRearrangementQueries solution = new Solution2983_PalindromeRearrangementQueries();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  s = "abcabc", queries = [[1,1,3,5],[0,2,5,5]]
        // Output: [true,true]
        String s = "abcabc";
        int[][] queries = new int[][]{{1, 1, 3, 5}, {0, 2, 5, 5}};
        boolean[] expected = new boolean[]{true, true};

        boolean[] actual = solution.canMakePalindromeQueries(s, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  s = "abbcdecbba", queries = [[0,2,7,9]]
        // Output: [false]
        String s = "abbcdecbba";
        int[][] queries = new int[][]{{0, 2, 7, 9}};
        boolean[] expected = new boolean[]{false};

        boolean[] actual = solution.canMakePalindromeQueries(s, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  s = "acbcab", queries = [[1,2,4,5]]
        // Output: [true]
        String s = "acbcab";
        int[][] queries = new int[][]{{1, 2, 4, 5}};
        boolean[] expected = new boolean[]{true};

        boolean[] actual = solution.canMakePalindromeQueries(s, queries);

        assertArrayEquals(expected, actual);
    }
}
