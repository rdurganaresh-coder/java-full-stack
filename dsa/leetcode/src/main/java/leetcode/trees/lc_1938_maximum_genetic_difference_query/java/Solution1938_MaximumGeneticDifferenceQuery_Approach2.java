package leetcode.trees.lc_1938_maximum_genetic_difference_query.java;

// Problem: Maximum Genetic Difference Query
// Approach 2/3: Bit Trie on Tree Path | Efficient DFS Solution 
// Source: https://leetcode.com/problems/maximum-genetic-difference-query/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1938 - Maximum Genetic Difference Query (Hard)
 *
 * There is a rooted tree consisting of n nodes numbered 0 to n - 1. Each node's number denotes its unique
 * genetic value (i.e. the genetic value of node x is x). The genetic difference between two genetic values
 * is defined as the bitwise-XOR of their values. You are given the integer array parents, where parents[i]
 * is the parent for node i. If node x is the root of the tree, then parents[x] == -1.
 *
 * You are also given the array queries where queries[i] = [node_i, val_i]. For each query i, find the
 * maximum genetic difference between val_i and p_i, where p_i is the genetic value of any node that is on
 * the path between node_i and the root (including node_i and the root). More formally, you want to maximize
 * val_i XOR p_i.
 *
 * Return an array ans where ans[i] is the answer to the i^th query.
 *
 * Example 1:
 *
 * Input: parents = [-1,0,1,1], queries = [[0,2],[3,2],[2,5]]
 * Output: [2,3,7]
 * Explanation: The queries are processed as follows:
 * - [0,2]: The node with the maximum genetic difference is 0, with a difference of 2 XOR 0 = 2.
 * - [3,2]: The node with the maximum genetic difference is 1, with a difference of 2 XOR 1 = 3.
 * - [2,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
 *
 * Example 2:
 *
 * Input: parents = [3,7,-1,2,0,7,0,2], queries = [[4,6],[1,15],[0,5]]
 * Output: [6,14,7]
 * Explanation: The queries are processed as follows:
 * - [4,6]: The node with the maximum genetic difference is 0, with a difference of 6 XOR 0 = 6.
 * - [1,15]: The node with the maximum genetic difference is 1, with a difference of 15 XOR 1 = 14.
 * - [0,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
 *
 * Constraints:
 *
 * - 2 <= parents.length <= 10^5
 *
 * - 0 <= parents[i] <= parents.length - 1 for every node i that is not the root.
 *
 * - parents[root] == -1
 *
 * - 1 <= queries.length <= 3 * 10^4
 *
 * - 0 <= node_i <= parents.length - 1
 *
 * - 0 <= val_i <= 2 * 10^5
 */
public class Solution1938_MaximumGeneticDifferenceQuery_Approach2 {
    class Node {
        Node[] links;
        int cnt;

        Node() {
            links = new Node[2];
            cnt = 0;
        }
    }

    class Trie {
        Node root;

        Trie() {
            root = new Node();
        }

        void insert(int num) {
            Node curr = root;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                if (curr.links[bit] == null) curr.links[bit] = new Node();
                curr = curr.links[bit];
                curr.cnt++;
            }
        }

        void remove(int num) {
            Node curr = root;
            for (int i = 31; i >= 0; i--) {
                int bit = (num >> i) & 1;
                curr = curr.links[bit];
                curr.cnt--;
            }
        }

        int getmaxXOR(int val) {
            Node curr = root;
            int ans = 0;

            for (int i = 31; i >= 0; i--) {
                int bit = (val >> i) & 1;

                if (curr.links[1 - bit] != null && curr.links[1 - bit].cnt != 0) {
                    ans |= (1 << i);
                    curr = curr.links[1 - bit];
                } 
                else curr = curr.links[bit];
            }
            return ans;
        }
    }

    public int[] res;
    public HashMap<Integer, List<int[]>> map;
    public List<List<Integer>> tree;
    public Trie t;

    public int[] maxGeneticDifference(int[] parent, int[][] q) {
        tree = new ArrayList<>();
        int n = parent.length;

        for (int i = 0; i < n; i++) tree.add(new ArrayList<>());

        int root = -1;
        for (int i = 0; i < n; i++) {
            if (parent[i] == -1) {
                root = i;
                continue;
            }
            tree.get(parent[i]).add(i);
        }

        map = new HashMap<>();
        for (int i = 0; i < q.length; i++) {
            map.putIfAbsent(q[i][0], new ArrayList<>());
            map.get(q[i][0]).add(new int[]{q[i][1], i});
        }

        t = new Trie();
        res = new int[q.length];

        dfs(root);
        return res;
    }

    public void dfs(int root) {
        t.insert(root);

        if (map.containsKey(root)) {
            List<int[]> rootq = map.get(root);
            for (int[] qs : rootq) {
                int maxxor = t.getmaxXOR(qs[0]);
                res[qs[1]] = maxxor;
            }
        }

        for (int child : tree.get(root)) dfs(child);

        t.remove(root);
    }
}
