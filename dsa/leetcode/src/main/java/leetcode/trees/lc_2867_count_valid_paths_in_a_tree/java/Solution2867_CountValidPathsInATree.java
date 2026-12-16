package leetcode.trees.lc_2867_count_valid_paths_in_a_tree.java;

// Problem: Count Valid Paths in a Tree
// Approach 1/1: Count Valid Paths in a Tree | DFS + Connected Components + Number Theory | Java
// Source: https://leetcode.com/problems/count-valid-paths-in-a-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2867 - Count Valid Paths in a Tree (Hard)
 *
 * There is an undirected tree with n nodes labeled from 1 to n. You are given the integer n and a 2D
 * integer array edges of length n - 1, where edges[i] = [u_i, v_i] indicates that there is an edge between
 * nodes u_i and v_i in the tree.
 *
 * Return the number of valid paths in the tree.
 *
 * A path (a, b) is valid if there exists exactly one prime number among the node labels in the path from a to b.
 *
 * Note that:
 *
 * - The path (a, b) is a sequence of distinct nodes starting with node a and ending with node b such that
 * every two adjacent nodes in the sequence share an edge in the tree.
 *
 * - Path (a, b) and path (b, a) are considered the same and counted only once.
 *
 * Example 1:
 *
 * Input: n = 5, edges = [[1,2],[1,3],[2,4],[2,5]]
 * Output: 4
 * Explanation: The pairs with exactly one prime number on the path between them are:
 * - (1, 2) since the path from 1 to 2 contains prime number 2.
 * - (1, 3) since the path from 1 to 3 contains prime number 3.
 * - (1, 4) since the path from 1 to 4 contains prime number 2.
 * - (2, 4) since the path from 2 to 4 contains prime number 2.
 * It can be shown that there are only 4 valid paths.
 *
 * Example 2:
 *
 * Input: n = 6, edges = [[1,2],[1,3],[2,4],[3,5],[3,6]]
 * Output: 6
 * Explanation: The pairs with exactly one prime number on the path between them are:
 * - (1, 2) since the path from 1 to 2 contains prime number 2.
 * - (1, 3) since the path from 1 to 3 contains prime number 3.
 * - (1, 4) since the path from 1 to 4 contains prime number 2.
 * - (1, 6) since the path from 1 to 6 contains prime number 3.
 * - (2, 4) since the path from 2 to 4 contains prime number 2.
 * - (3, 6) since the path from 3 to 6 contains prime number 3.
 * It can be shown that there are only 6 valid paths.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 1 <= u_i, v_i <= n
 *
 * - The input is generated such that edges represent a valid tree.
 */
public class Solution2867_CountValidPathsInATree {
    public long countPaths(int n, int[][] edges) {

        boolean[] isPrime = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            if (prime(i)) isPrime[i] = true;
        }

        Map<Integer, List<Integer>> map = new HashMap<>();

        for (int i = 0; i < n - 1; i++) {
            int u = edges[i][0];
            int v = edges[i][1];

            map.computeIfAbsent(u, k -> new ArrayList<>()).add(v);
            map.computeIfAbsent(v, k -> new ArrayList<>()).add(u);
        }

        int[] componentSize = new int[n + 1];

        boolean[] visited = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            if (!visited[i] && !isPrime[i]) {

                List<Integer> component = new ArrayList<>();

                dfs(i, map, visited, isPrime, component);

                int size = component.size();

                for (int node : component) {
                    componentSize[node] = size;
                }
            }
        }

        long ans = 0L;

        for (int i = 1; i <= n; i++) {

            if (!isPrime[i]) continue;

            long sum = 0L;

            List<Integer> neighbors = map.get(i);

            for (int neighbor : neighbors) {
                if (isPrime[neighbor]) continue;
                
                long size = componentSize[neighbor];
                ans += size + size * sum;

                sum += size;
            }
        }

        return ans;
    }

    public void dfs(int node, Map<Integer, List<Integer>> map, boolean[] visited, boolean[] isPrime, List<Integer> component) {

        Stack<Integer> stack = new Stack<>();

        stack.push(node);
        visited[node] = true;
        component.add(node);

        while (!stack.isEmpty()) {

            int curr = stack.pop();

            List<Integer> neighbors =
                map.getOrDefault(curr, Collections.emptyList());

            for (int neighbor : neighbors) {

                if (!visited[neighbor] && !isPrime[neighbor]) {

                    stack.push(neighbor);
                    visited[neighbor] = true;
                    component.add(neighbor);
                }
            }
        }
    }

    public boolean prime(int n) {
        if (n == 1) return false;
        if (n == 2) return true;
        if (n % 2 == 0) return false;

        for (int i = 3; i * i <= n; i += 2) {
            if (n % i == 0) return false;
        }

        return true;
    }
}
