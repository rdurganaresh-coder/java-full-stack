package leetcode.graphs.lc_2959_number_of_possible_sets_of_closing_branches.java;

// Problem: Number of Possible Sets of Closing Branches
// Approach 1/3: Floyd + DFS O(n^3 * 2^n) with explain.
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
public class Solution2959_NumberOfPossibleSetsOfClosingBranches_Approach1 {
    static int[][] dist = new int[10][10]; // use this to "delete"
    static int[][] temp = new int[10][10]; // store the oringal edges

    static boolean[] seen = new boolean[10]; // used in dfs
    int n, max; // n: number of, max: maxDistance

    public int numberOfSets(int a, int maxDistance, int[][] roads) {
        n = a;
        max = maxDistance;
        if(n == 1)return 2;//there is only two possible for one node.

        // clear the old data as we use static memory in java
        for (int i = 0; i < n; i++) {
            seen[i] = false;
            for (int j = 0; j < n; j++) {
                temp[i][j] = Integer.MAX_VALUE;// set each weight from i to j is inf
            }
            temp[i][i] = 0; // i to itself is 0
        }

        // build the graph
        for (int[] road : roads) {
            int u = road[0], v = road[1], w = road[2];
            // bi-direction
            // min is uesd to avoid same edge with different weight.
            temp[u][v] = Math.min(temp[u][v], w);
            temp[v][u] = Math.min(temp[v][u], w);
        }
        if(n == 2)return temp[0][1] <= maxDistance ? 4 : 3;
        // begin dfs
        return f(0);
    }

    // clear previous dfs' effect 
    void clear(){
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dist[i][j] = temp[i][j];
            }
        }
    }

    // dfs
    int f(int start){
        if(start == n)return floyd() ? 1 : 0; // base case
        int ans = f(start+1); // not choose
        seen[start] = true; // choose
        ans += f(start+1); // choose
        seen[start] = false; // backtracking
        return ans;
    }

    boolean floyd(){
        clear();
        for (int k = 0; k < n; k++) {
            if(seen[k])continue;// if k is a "deleting" node
            for (int i = 0; i < n; i++) {
                if(seen[i])continue;//if i is a "deleting" node
                for (int j = 0; j < n; j++) {
                    if(seen[j])continue;//if j is a "deleting" node
                    if(dist[i][k] == Integer.MAX_VALUE || dist[k][j] == Integer.MAX_VALUE)continue;// if no road, continue
                    dist[i][j] = Math.min(dist[i][j], dist[i][k]+dist[k][j]); // update dist between i and j.
                }
            }
        }
        // check if "deleting" all node in this combation.
        for (int i = 0; i < n; i++) {
            if(seen[i])continue; 
            for (int j = 0; j < n; j++) {
                if(seen[j])continue;
                if(dist[i][j] > max)return false;// invalid
            }
        }
        return true; // valid
    }
}
