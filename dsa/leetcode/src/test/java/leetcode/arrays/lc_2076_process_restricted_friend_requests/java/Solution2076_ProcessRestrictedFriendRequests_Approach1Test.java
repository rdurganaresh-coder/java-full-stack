package leetcode.arrays.lc_2076_process_restricted_friend_requests.java;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.*;

import static org.junit.jupiter.api.Assertions.*;

/**
 * Unit tests for {@link Solution2076_ProcessRestrictedFriendRequests_Approach1}.
 * Problem: Process Restricted Friend Requests - https://leetcode.com/problems/process-restricted-friend-requests/
 *
 * Test cases are generated from the examples in the problem statement.
 */
class Solution2076_ProcessRestrictedFriendRequests_Approach1Test {

    private final Solution2076_ProcessRestrictedFriendRequests_Approach1 solution = new Solution2076_ProcessRestrictedFriendRequests_Approach1();

    @Test
    @DisplayName("Example 1")
    void example1() {
        // Input:  n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
        // Output: [true,false]
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{0, 2}, {2, 1}};
        boolean[] expected = new boolean[]{true, false};

        boolean[] actual = solution.friendRequests(n, restrictions, requests);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 2")
    void example2() {
        // Input:  n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
        // Output: [true,false]
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{1, 2}, {0, 2}};
        boolean[] expected = new boolean[]{true, false};

        boolean[] actual = solution.friendRequests(n, restrictions, requests);

        assertArrayEquals(expected, actual);
    }

    @Test
    @DisplayName("Example 3")
    void example3() {
        // Input:  n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
        // Output: [true,false,true,false]
        int n = 5;
        int[][] restrictions = new int[][]{{0, 1}, {1, 2}, {2, 3}};
        int[][] requests = new int[][]{{0, 4}, {1, 2}, {3, 1}, {3, 4}};
        boolean[] expected = new boolean[]{true, false, true, false};

        boolean[] actual = solution.friendRequests(n, restrictions, requests);

        assertArrayEquals(expected, actual);
    }
}
