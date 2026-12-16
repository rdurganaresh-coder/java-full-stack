package leetcode.graphs.lc_2959_number_of_possible_sets_of_closing_branches.java;

// Problem: Number of Possible Sets of Closing Branches
// Approach 3/3: Backtracking for Subsets and Floyd Warshall for Distance
// Source: https://leetcode.com/problems/number-of-possible-sets-of-closing-branches/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2959 - Number of Possible Sets of Closing Branches (Hard)
 *
 * There is a company with n branches across the country, some of which are connected by roads. Initially,
 * all branches are reachable from each other by traveling some roads.
 *
 * The company has realized that they are spending an excessive amount of time traveling between their
 * branches. As a result, they have decided to close down some of these branches (possibly none). However,
 * they want to ensure that the remaining branches have a distance of at most maxDistance from each other.
 *
 * The distance between two branches is the minimum total traveled length needed to reach one branch from
 * another.
 *
 * You are given integers n, maxDistance, and a 0-indexed 2D array roads, where roads[i] = [u_i, v_i, w_i]
 * represents the undirected road between branches u_i and v_i with length w_i.
 *
 * Return the number of possible sets of closing branches, so that any branch has a distance of at most
 * maxDistance from any other.
 *
 * Note that, after closing a branch, the company will no longer have access to any roads connected to it.
 *
 * Note that, multiple roads are allowed.
 *
 * Example 1:
 *
 * Input: n = 3, maxDistance = 5, roads = [[0,1,2],[1,2,10],[0,2,10]]
 * Output: 5
 * Explanation: The possible sets of closing branches are:
 * - The set [2], after closing, active branches are [0,1] and they are reachable to each other within
 * distance 2.
 * - The set [0,1], after closing, the active branch is [2].
 * - The set [1,2], after closing, the active branch is [0].
 * - The set [0,2], after closing, the active branch is [1].
 * - The set [0,1,2], after closing, there are no active branches.
 * It can be proven, that there are only 5 possible sets of closing branches.
 *
 * Example 2:
 *
 * Input: n = 3, maxDistance = 5, roads = [[0,1,20],[0,1,10],[1,2,2],[0,2,2]]
 * Output: 7
 * Explanation: The possible sets of closing branches are:
 * - The set [], after closing, active branches are [0,1,2] and they are reachable to each other within
 * distance 4.
 * - The set [0], after closing, active branches are [1,2] and they are reachable to each other within
 * distance 2.
 * - The set [1], after closing, active branches are [0,2] and they are reachable to each other within
 * distance 2.
 * - The set [0,1], after closing, the active branch is [2].
 * - The set [1,2], after closing, the active branch is [0].
 * - The set [0,2], after closing, the active branch is [1].
 * - The set [0,1,2], after closing, there are no active branches.
 * It can be proven, that there are only 7 possible sets of closing branches.
 *
 * Example 3:
 *
 * Input: n = 1, maxDistance = 10, roads = []
 * Output: 2
 * Explanation: The possible sets of closing branches are:
 * - The set [], after closing, the active branch is [0].
 * - The set [0], after closing, there are no active branches.
 * It can be proven, that there are only 2 possible sets of closing branches.
 *
 * Constraints:
 *
 * - 1 <= n <= 10
 *
 * - 1 <= maxDistance <= 10^5
 *
 * - 0 <= roads.length <= 1000
 *
 * - roads[i].length == 3
 *
 * - 0 <= u_i, v_i <= n - 1
 *
 * - u_i != v_i
 *
 * - 1 <= w_i <= 1000
 *
 * - All branches are reachable from each other by traveling some roads.
 */
public class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach3 {

     public int numberOfSets(int n, int maxDistance, int[][] roads) {
        int validSubsets = 0;
        List<Set<Integer>> subsets = generateSubsets(n);
        System.out.println(subsets);

        for (Set<Integer> subset: subsets) {
            if (subset.isEmpty()) {
                validSubsets++;
            } else {
                if (isValidSubset(new ArrayList<>(subset), n, maxDistance, roads)) {
                    validSubsets++;
                }
            }
        }

        return validSubsets;
    }

    public List<Set<Integer>> generateSubsets(int n) {
        List<Set<Integer>> subsets = new ArrayList<>();
        generateSubsets(n, new HashSet<>(), subsets, 0);
        return subsets;
    }

    private void generateSubsets(int n, Set<Integer> currentSubset, List<Set<Integer>> result, int index) {
        if (index == n) {
            result.add(new HashSet<>(currentSubset));
            return;
        }

        // exclude the current element and create subsets
        generateSubsets(n, currentSubset, result, index + 1);
        
        // include the current element and create subsets
        currentSubset.add(index);
        generateSubsets(n, currentSubset, result, index + 1);
        currentSubset.remove(index);
    }

    private boolean isValidSubset(List<Integer> subset, int n, int maxDistance, int[][] roads) {
        if (subset.size() <= 1) {
            return true;
        }

        int[][] dist = new int[n][n];
        for (int[] row : dist) {
            Arrays.fill(row, Integer.MAX_VALUE / 2);
        }
        for (int i = 0; i < n; i++) {
            dist[i][i] = 0;
        }

        for (int[] road : roads) {
            int u = road[0];
            int v = road[1]; 
            int w = road[2];
            if (subset.contains(u) && subset.contains(v)) {
                dist[u][v] = Math.min(dist[u][v], w);
                dist[v][u] = Math.min(dist[v][u], w);
            }
        }

        // Floyd-Warshall algorithm to compute shortest paths
        for (int k = 0; k < n; k++) {
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {
                    if (dist[i][j] > dist[i][k] + dist[k][j]) {
                        dist[i][j] = dist[i][k] + dist[k][j];
                    }
                }
            }
        }

        for (int i = 0; i < subset.size(); i++) {
            for (int j = i + 1; j < subset.size(); j++) {
                int u = subset.get(i);
                int v = subset.get(j);
                if (dist[u][v] > maxDistance) {
                    return false;
                }
            }
        }
        return true;
    }
}
