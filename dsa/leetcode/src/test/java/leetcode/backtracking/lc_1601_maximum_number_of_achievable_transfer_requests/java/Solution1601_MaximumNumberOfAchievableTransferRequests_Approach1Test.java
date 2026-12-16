package leetcode.backtracking.lc_1601_maximum_number_of_achievable_transfer_requests.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1}.
 * Problem: Maximum Number of Achievable Transfer Requests - https://leetcode.com/problems/maximum-number-of-achievable-transfer-requests/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1Test {

    private final Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1 solution = new Solution1601_MaximumNumberOfAchievableTransferRequests_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 5, requests = [[0,1],[1,0],[0,1],[1,2],[2,0],[3,4]]
        // Output: 5
        int n = 5;
        int[][] requests = new int[][]{{0, 1}, {1, 0}, {0, 1}, {1, 2}, {2, 0}, {3, 4}};
        int expected = 5;

        int actual = solution.maximumRequests(n, requests);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, requests = [[0,0],[1,2],[2,1]]
        // Output: 3
        int n = 3;
        int[][] requests = new int[][]{{0, 0}, {1, 2}, {2, 1}};
        int expected = 3;

        int actual = solution.maximumRequests(n, requests);

        assertEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 4, requests = [[0,3],[3,1],[1,2],[2,0]]
        // Output: 4
        int n = 4;
        int[][] requests = new int[][]{{0, 3}, {3, 1}, {1, 2}, {2, 0}};
        int expected = 4;

        int actual = solution.maximumRequests(n, requests);

        assertEquals(expected, actual);
    }
}
