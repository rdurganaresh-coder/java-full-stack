package leetcode.arrays.lc_3310_remove_methods_from_project.java;

// Problem: Remove Methods From Project
// Approach 2/3: Breath First Search + Greedy | Simple Implementation
// Source: https://leetcode.com/problems/remove-methods-from-project/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3310 - Remove Methods From Project (Medium)
 *
 * You are maintaining a project that has n methods numbered from 0 to n - 1.
 *
 * You are given two integers n and k, and a 2D integer array invocations, where invocations[i] = [a_i, b_i]
 * indicates that method a_i invokes method b_i.
 *
 * There is a known bug in method k. Method k, along with any method invoked by it, either directly or
 * indirectly, are considered suspicious and we aim to remove them.
 *
 * A group of methods can only be removed if no method outside the group invokes any methods within it.
 *
 * Return an array containing all the remaining methods after removing all the suspicious methods. You may
 * return the answer in any order. If it is not possible to remove all the suspicious methods, none should
 * be removed.
 *
 * Example 1:
 *
 * Input: n = 4, k = 1, invocations = [[1,2],[0,1],[3,2]]
 *
 * Output: [0,1,2,3]
 *
 * Explanation:
 *
 * Method 2 and method 1 are suspicious, but they are directly invoked by methods 3 and 0, which are not
 * suspicious. We return all elements without removing anything.
 *
 * Example 2:
 *
 * Input: n = 5, k = 0, invocations = [[1,2],[0,2],[0,1],[3,4]]
 *
 * Output: [3,4]
 *
 * Explanation:
 *
 * Methods 0, 1, and 2 are suspicious and they are not directly invoked by any other method. We can remove them.
 *
 * Example 3:
 *
 * Input: n = 3, k = 2, invocations = [[1,2],[0,1],[2,0]]
 *
 * Output: []
 *
 * Explanation:
 *
 * All methods are suspicious. We can remove them.
 *
 * Constraints:
 *
 * - 1 <= n <= 10^5
 *
 * - 0 <= k <= n - 1
 *
 * - 0 <= invocations.length <= 2 * 10^5
 *
 * - invocations[i] == [a_i, b_i]
 *
 * - 0 <= a_i, b_i <= n - 1
 *
 * - a_i != b_i
 *
 * - invocations[i] != invocations[j]
 */
public class Solution3310_RemoveMethodsFromProject_Approach2 {
    public List<Integer> remainingMethods(int n, int k, int[][] invocations) {
        List<Integer>[] edges = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            edges[i] = new ArrayList<>();
        }
        int[] inDegree = new int[n];

        for (int[] inv : invocations) {
            edges[inv[0]].add(inv[1]);
            inDegree[inv[1]]++;
        }

        Queue<Integer> queue = new ArrayDeque<>();
        queue.offer(k);
        boolean[] sus = new boolean[n];
        sus[k] = true;


        while (!queue.isEmpty()) {
            int u = queue.poll();
            for (int v : edges[u]) {
                inDegree[v]--;

                if (!sus[v]) {
                    queue.offer(v);
                    sus[v] = true;
                }
            }
        }

        boolean canRemoveAll = true;
        List<Integer> rem = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            if (sus[i] && inDegree[i] > 0) {
                canRemoveAll = false;
                break;
            } else if (!sus[i]) {
                rem.add(i);
            }
        }

        if (!canRemoveAll) {
            List<Integer> allNodes = new ArrayList<>(n);
            for (int i = 0; i < n; i++) {
                allNodes.add(i);
            }
            return allNodes;
        }

        return rem;
    }
}
