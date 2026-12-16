package leetcode.arrays.lc_2076_process_restricted_friend_requests.java;

// Problem: Process Restricted Friend Requests
// Approach 2/3: ✅ Can We Be Friends? Just & and See | Union-Find + Two Bitmasks
// Source: https://leetcode.com/problems/process-restricted-friend-requests/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2076 - Process Restricted Friend Requests (Hard)
 *
 * You are given an integer n indicating the number of people in a network. Each person is labeled from 0 to
 * n - 1.
 *
 * You are also given a 0-indexed 2D integer array restrictions, where restrictions[i] = [x_i, y_i] means
 * that person x_i and person y_i cannot become friends, either directly or indirectly through other people.
 *
 * Initially, no one is friends with each other. You are given a list of friend requests as a 0-indexed 2D
 * integer array requests, where requests[j] = [u_j, v_j] is a friend request between person u_j and person
 * v_j.
 *
 * A friend request is successful if u_j and v_j can be friends. Each friend request is processed in the
 * given order (i.e., requests[j] occurs before requests[j + 1]), and upon a successful request, u_j and v_j
 * become direct friends for all future friend requests.
 *
 * Return a boolean array result, where each result[j] is true if the j^th friend request is successful or
 * false if it is not.
 *
 * Note: If u_j and v_j are already direct friends, the request is still successful.
 *
 * Example 1:
 *
 * Input: n = 3, restrictions = [[0,1]], requests = [[0,2],[2,1]]
 * Output: [true,false]
 * Explanation:
 * Request 0: Person 0 and person 2 can be friends, so they become direct friends.
 * Request 1: Person 2 and person 1 cannot be friends since person 0 and person 1 would be indirect friends
 * (1--2--0).
 *
 * Example 2:
 *
 * Input: n = 3, restrictions = [[0,1]], requests = [[1,2],[0,2]]
 * Output: [true,false]
 * Explanation:
 * Request 0: Person 1 and person 2 can be friends, so they become direct friends.
 * Request 1: Person 0 and person 2 cannot be friends since person 0 and person 1 would be indirect friends
 * (0--2--1).
 *
 * Example 3:
 *
 * Input: n = 5, restrictions = [[0,1],[1,2],[2,3]], requests = [[0,4],[1,2],[3,1],[3,4]]
 * Output: [true,false,true,false]
 * Explanation:
 * Request 0: Person 0 and person 4 can be friends, so they become direct friends.
 * Request 1: Person 1 and person 2 cannot be friends since they are directly restricted.
 * Request 2: Person 3 and person 1 can be friends, so they become direct friends.
 * Request 3: Person 3 and person 4 cannot be friends since person 0 and person 1 would be indirect friends
 * (0--4--3--1).
 *
 * Constraints:
 *
 * - 2 <= n <= 1000
 *
 * - 0 <= restrictions.length <= 1000
 *
 * - restrictions[i].length == 2
 *
 * - 0 <= x_i, y_i <= n - 1
 *
 * - x_i != y_i
 *
 * - 1 <= requests.length <= 1000
 *
 * - requests[j].length == 2
 *
 * - 0 <= u_j, v_j <= n - 1
 *
 * - u_j != v_j
 */
public class Solution2076_ProcessRestrictedFriendRequests_Approach2 {
    private int[] parent;

    private int find(int i) {
        while (parent[i] != i) i = parent[i] = parent[parent[i]];
        return i;
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        parent = IntStream.range(0, n).toArray();

        BitSet[] friends = new BitSet[n], banned = new BitSet[n];
        for (int i = 0; i < n; i++) {
            friends[i] = new BitSet(n);  // friends[b]: the group of leader b, bit i is person i
            friends[i].set(i);
            banned[i] = new BitSet(n);  // banned[b]: everyone that group cannot take in
        }
        for (int[] restriction : restrictions) {
            int x = restriction[0], y = restriction[1];
            banned[x].set(y);
            banned[y].set(x);
        }

        boolean[] result = new boolean[requests.length];
        for (int j = 0; j < requests.length; j++) {
            int u = find(requests[j][0]), v = find(requests[j][1]);
            boolean ok = !friends[u].intersects(banned[v]);  // nobody in one group is banned for the other
            if (ok) {
                parent[v] = u;  // the two groups join
                friends[u].or(friends[v]);
                banned[u].or(banned[v]);
            }
            result[j] = ok;
        }
        return result;
    }
}
