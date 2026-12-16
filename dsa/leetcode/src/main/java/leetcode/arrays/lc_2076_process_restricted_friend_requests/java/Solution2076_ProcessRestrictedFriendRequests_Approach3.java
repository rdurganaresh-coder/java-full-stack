package leetcode.arrays.lc_2076_process_restricted_friend_requests.java;

// Problem: Process Restricted Friend Requests
// Approach 3/3: 90ms | Beats 88.99% 👏 || Easy Approach and Step-by-Step Breakdown 💯🔥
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
public class Solution2076_ProcessRestrictedFriendRequests_Approach3 {
    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        int[] parent = new int[n];
        int[] rank = new int[n];
        for (int i = 0; i < n; i++) parent[i] = i;
        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            int u = requests[i][0], v = requests[i][1];
            int pu = find(parent, u), pv = find(parent, v);
            if (pu == pv) {
                ans[i] = true;
                continue;
            }
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(parent, r[0]), y = find(parent, r[1]);
                if ((x == pu && y == pv) || (x == pv && y == pu)) {
                    ok = false;
                    break;
                }
            }
            if (ok) {
                unite(parent, rank, u, v);
                ans[i] = true;
            } else {
                ans[i] = false;
            }
        }
        return ans;
    }
    private int find(int[] parent, int x) {
        while (parent[x] != x) {
            parent[x] = parent[parent[x]];
            x = parent[x];
        }
        return x;
    }
    private void unite(int[] parent, int[] rank, int a, int b) {
        a = find(parent, a); b = find(parent, b);
        if (a == b) return;
        if (rank[a] < rank[b]) {
            int t = a; a = b; b = t;
        }
        parent[b] = a;
        if (rank[a] == rank[b]) rank[a]++;
    }
}
