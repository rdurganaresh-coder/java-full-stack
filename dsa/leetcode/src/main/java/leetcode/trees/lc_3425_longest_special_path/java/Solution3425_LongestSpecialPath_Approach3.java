package leetcode.trees.lc_3425_longest_special_path.java;

// Problem: Longest Special Path
// Approach 3/3: Java Solution
// Source: https://leetcode.com/problems/longest-special-path/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3425 - Longest Special Path (Hard)
 *
 * You are given an undirected tree rooted at node 0 with n nodes numbered from 0 to n - 1, represented by a
 * 2D array edges of length n - 1, where edges[i] = [u_i, v_i, length_i] indicates an edge between nodes u_i
 * and v_i with length length_i. You are also given an integer array nums, where nums[i] represents the
 * value at node i.
 *
 * A special path is defined as a downward path from an ancestor node to a descendant node such that all the
 * values of the nodes in that path are unique.
 *
 * Note that a path may start and end at the same node.
 *
 * Return an array result of size 2, where result[0] is the length of the longest special path, and
 * result[1] is the minimum number of nodes in all possible longest special paths.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,2],[1,2,3],[1,3,5],[1,4,4],[2,5,6]], nums = [2,1,2,1,3,1]
 *
 * Output: [6,2]
 *
 * Explanation:
 *
 * In the image below, nodes are colored by their corresponding values in nums
 *
 * The longest special paths are 2 -> 5 and 0 -> 1 -> 4, both having a length of 6. The minimum number of
 * nodes across all longest special paths is 2.
 *
 * Example 2:
 *
 * Input: edges = [[1,0,8]], nums = [2,2]
 *
 * Output: [0,1]
 *
 * Explanation:
 *
 * The longest special paths are 0 and 1, both having a length of 0. The minimum number of nodes across all
 * longest special paths is 1.
 *
 * Constraints:
 *
 * - 2 <= n <= 5 * 10^4
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 3
 *
 * - 0 <= u_i, v_i < n
 *
 * - 1 <= length_i <= 10^3
 *
 * - nums.length == n
 *
 * - 0 <= nums[i] <= 5 * 10^4
 *
 * - The input is generated such that edges represents a valid tree.
 */
public class Solution3425_LongestSpecialPath_Approach3 {
    public int[] longestSpecialPath(int[][] edges, int[] nums) {
        int n = nums.length;

        // Adjacency list as linked arrays
        int[] head = new int[n], next = new int[2 * (n - 1)], to = new int[2 * (n - 1)], wt = new int[2 * (n - 1)];
        Arrays.fill(head, -1);
        int ec = 0;
        for (int[] e : edges) {
            to[ec] = e[1]; wt[ec] = e[2]; next[ec] = head[e[0]]; head[e[0]] = ec++;
            to[ec] = e[0]; wt[ec] = e[2]; next[ec] = head[e[1]]; head[e[1]] = ec++;
        }

        int maxVal = 0;
        for (int x : nums) maxVal = Math.max(maxVal, x);
        int[] lastSeen = new int[maxVal + 1];
        Arrays.fill(lastSeen, -1);

        // Per-depth state of the current root-to-node path
        int[] node = new int[n], startAt = new int[n], prevAt = new int[n], iter = new int[n];
        long[] distAt = new long[n];

        long bestLen = -1;
        int bestCnt = Integer.MAX_VALUE;

        // Enter root at depth 0
        int d = 0;
        node[0] = 0;
        distAt[0] = 0;
        prevAt[0] = lastSeen[nums[0]];
        startAt[0] = 0;
        lastSeen[nums[0]] = 0;
        iter[0] = head[0];
        bestLen = 0;
        bestCnt = 1;

        while (d >= 0) {
            int u = node[d];
            int e = iter[d];
            int parent = d > 0 ? node[d - 1] : -1;

            // Skip the edge back to the parent
            while (e != -1 && to[e] == parent) e = next[e];

            if (e != -1) {
                iter[d] = next[e];
                int v = to[e];
                int nd = d + 1;

                node[nd] = v;
                distAt[nd] = distAt[d] + wt[e];
                prevAt[nd] = lastSeen[nums[v]];
                startAt[nd] = Math.max(startAt[d], prevAt[nd] + 1);
                lastSeen[nums[v]] = nd;
                iter[nd] = head[v];

                long len = distAt[nd] - distAt[startAt[nd]];
                int cnt = nd - startAt[nd] + 1;
                if (len > bestLen || (len == bestLen && cnt < bestCnt)) {
                    bestLen = len;
                    bestCnt = cnt;
                }
                d = nd;
            } else {
                // Leave u: restore its value's previous depth
                lastSeen[nums[u]] = prevAt[d];
                d--;
            }
        }

        return new int[]{(int) bestLen, bestCnt};
    }
}
