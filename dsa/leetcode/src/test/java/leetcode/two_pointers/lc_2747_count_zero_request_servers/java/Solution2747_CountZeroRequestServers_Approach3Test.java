package leetcode.two_pointers.lc_2747_count_zero_request_servers.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2747_CountZeroRequestServers_Approach3}.
 * Problem: Count Zero Request Servers - https://leetcode.com/problems/count-zero-request-servers/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2747_CountZeroRequestServers_Approach3Test {

    private final Solution2747_CountZeroRequestServers_Approach3 solution = new Solution2747_CountZeroRequestServers_Approach3();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, logs = [[1,3],[2,6],[1,5]], x = 5, queries = [10,11]
        // Output: [1,2]
        int n = 3;
        int[][] logs = new int[][]{{1, 3}, {2, 6}, {1, 5}};
        int x = 5;
        int[] queries = new int[]{10, 11};
        int[] expected = new int[]{1, 2};

        int[] actual = solution.countServers(n, logs, x, queries);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, logs = [[2,4],[2,1],[1,2],[3,1]], x = 2, queries = [3,4]
        // Output: [0,1]
        int n = 3;
        int[][] logs = new int[][]{{2, 4}, {2, 1}, {1, 2}, {3, 1}};
        int x = 2;
        int[] queries = new int[]{3, 4};
        int[] expected = new int[]{0, 1};

        int[] actual = solution.countServers(n, logs, x, queries);

        assertArrayEquals(expected, actual);
    }
}
