package leetcode.trees.lc_3331_find_subtree_sizes_after_changes.java;

// Problem: Find Subtree Sizes After Changes
// Approach 2/3: ✅ Efficient Solution → ⏳ O(n) | DFS + Ancestor Tracking
// Source: https://leetcode.com/problems/find-subtree-sizes-after-changes/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3331 - Find Subtree Sizes After Changes (Medium)
 *
 * You are given a tree rooted at node 0 that consists of n nodes numbered from 0 to n - 1. The tree is
 * represented by an array parent of size n, where parent[i] is the parent of node i. Since node 0 is the
 * root, parent[0] == -1.
 *
 * You are also given a string s of length n, where s[i] is the character assigned to node i.
 *
 * We make the following changes on the tree one time simultaneously for all nodes x from 1 to n - 1:
 *
 * - Find the closest node y to node x such that y is an ancestor of x, and s[x] == s[y].
 *
 * - If node y does not exist, do nothing.
 *
 * - Otherwise, remove the edge between x and its current parent and make node y the new parent of x by
 * adding an edge between them.
 *
 * Return an array answer of size n where answer[i] is the size of the subtree rooted at node i in the final
 * tree.
 *
 * Example 1:
 *
 * Input: parent = [-1,0,0,1,1,1], s = "abaabc"
 *
 * Output: [6,3,1,1,1,1]
 *
 * Explanation:
 *
 * The parent of node 3 will change from node 1 to node 0.
 *
 * Example 2:
 *
 * Input: parent = [-1,0,4,0,1], s = "abbba"
 *
 * Output: [5,2,1,1,1]
 *
 * Explanation:
 *
 * The following changes will happen at the same time:
 *
 * - The parent of node 4 will change from node 1 to node 0.
 *
 * - The parent of node 2 will change from node 4 to node 1.
 *
 * Constraints:
 *
 * - n == parent.length == s.length
 *
 * - 1 <= n <= 10^5
 *
 * - 0 <= parent[i] <= n - 1 for all i >= 1.
 *
 * - parent[0] == -1
 *
 * - parent represents a valid tree.
 *
 * - s consists only of lowercase English letters.
 */
public class Solution3331_FindSubtreeSizesAfterChanges_Approach2 {
    int[] ans;

    void dfs(int u, List<Integer>[] adj, String s,
             int[] p, int[] last) {
        int c = s.charAt(u) - 'a', old = last[c];

        if (u > 0 && old != -1) p[u] = old;
        last[c] = u;

        for (int v : adj[u])
            dfs(v, adj, s, p, last);

        last[c] = old;
    }

    int calc(int u, List<Integer>[] tree) {
        ans[u] = 1;
        for (int v : tree[u])
            ans[u] += calc(v, tree);
        return ans[u];
    }

    public int[] findSubtreeSizes(int[] p, String s) {
        int n = p.length;
        List<Integer>[] adj = new ArrayList[n];
        List<Integer>[] tree = new ArrayList[n];

        for (int i = 0; i < n; i++) {
            adj[i] = new ArrayList<>();
            tree[i] = new ArrayList<>();
        }

        for (int i = 1; i < n; i++)
            adj[p[i]].add(i);

        int[] last = new int[26];
        Arrays.fill(last, -1);
        dfs(0, adj, s, p, last);

        for (int i = 1; i < n; i++)
            tree[p[i]].add(i);

        ans = new int[n];
        calc(0, tree);
        return ans;
    }
}
