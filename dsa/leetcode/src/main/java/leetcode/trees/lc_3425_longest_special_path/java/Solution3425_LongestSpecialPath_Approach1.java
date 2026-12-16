package leetcode.trees.lc_3425_longest_special_path.java;

// Problem: Longest Special Path
// Approach 1/3: JAVA DFS APPROACH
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
public class Solution3425_LongestSpecialPath_Approach1 {
    public int[] longestSpecialPath(int[][] e, int[] n) {
        int sz = n.length;
        int maxVal = Integer.MIN_VALUE;
        List<List<int[]>> g = new ArrayList<>();
        for (int i = 0; i < sz; i++) {
            g.add(new ArrayList<>());
            maxVal = Math.max(n[i], maxVal);
        }

        // Build the graph using adjacency list representation
        for (int[] edge : e) {
            g.get(edge[0]).add(new int[]{edge[1], edge[2]});
            g.get(edge[1]).add(new int[]{edge[0], edge[2]});
        }

        // Last occurrence array for node values
        int[] last = new int[maxVal + 1];
        Arrays.fill(last, -1);

        // Initialize DFS state variables
        st.clear();
        s = 0;
        maxL = 0;
        minN = 1;

        // Perform DFS from the root node
        dfs(0, -1, 0, g, n, last);
        return new int[]{maxL, minN};
    }

    private List<int[]> st = new ArrayList<>();
    private int s, maxL, minN;

    private void dfs(int v, int p, int d, List<List<int[]>> g, int[] n, int[] last) {
        int idx = st.size();
        int oldPos = last[n[v]];
        int oldS = s;

        // Update the start position to avoid repeating values in the path
        if (oldPos != -1 && oldPos >= s) {
            s = oldPos + 1;
        }

        // Add current node to the stack and update the last occurrence of the node value
        st.add(new int[]{v, (int) d});
        last[n[v]] = idx;

        // If a valid path is found, check if it is the longest or if it needs updating
        if (idx >= s) {
            int len = d;
            if (s > 0) {
                len -= st.get(s)[1];
            }

            int nodes = idx - s + 1;
            if (len > maxL) {
                maxL = len;
                minN = nodes;
            } else if (len == maxL) {
                if (nodes < minN) {
                    minN = nodes;
                }
            }
        }

        // Explore all neighbors of the current node
        for (int[] edge : g.get(v)) {
            int neigh = edge[0];
            if (neigh == p) continue;
            dfs(neigh, v, d + edge[1], g, n, last);
        }

        // Backtrack and restore the last position of the node value
        last[n[v]] = oldPos;
        st.remove(st.size() - 1);
        s = oldS;
    }
}
