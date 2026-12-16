package leetcode.trees.lc_3486_longest_special_path_ii.java;

// Problem: Longest Special Path II
// Approach 3/3: ☕ Java solution
// Source: https://leetcode.com/problems/longest-special-path-ii/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3486 - Longest Special Path II (Hard)
 *
 * You are given an undirected tree rooted at node 0, with n nodes numbered from 0 to n - 1. This is
 * represented by a 2D array edges of length n - 1, where edges[i] = [u_i, v_i, length_i] indicates an edge
 * between nodes u_i and v_i with length length_i. You are also given an integer array nums, where nums[i]
 * represents the value at node i.
 *
 * A special path is defined as a downward path from an ancestor node to a descendant node in which all node
 * values are distinct, except for at most one value that may appear twice.
 *
 * Return an array result of size 2, where result[0] is the length of the longest special path, and
 * result[1] is the minimum number of nodes in all possible longest special paths.
 *
 * Example 1:
 *
 * Input: edges = [[0,1,1],[1,2,3],[1,3,1],[2,4,6],[4,7,2],[3,5,2],[3,6,5],[6,8,3]], nums = [1,1,0,3,1,2,1,1,0]
 *
 * Output: [9,3]
 *
 * Explanation:
 *
 * In the image below, nodes are colored by their corresponding values in nums.
 *
 * The longest special paths are 1 -> 2 -> 4 and 1 -> 3 -> 6 -> 8, both having a length of 9. The minimum
 * number of nodes across all longest special paths is 3.
 *
 * Example 2:
 *
 * Input: edges = [[1,0,3],[0,2,4],[0,3,5]], nums = [1,1,0,2]
 *
 * Output: [5,2]
 *
 * Explanation:
 *
 * The longest path is 0 -> 3 consisting of 2 nodes with a length of 5.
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
public class Solution3486_LongestSpecialPathIi_Approach3 {
    private int[] result = new int[2];
    private boolean[] visited;
    private List<List<int[]>> graph;
    private boolean[] used;
    private int[][] next;
    private int[] prev;
    
    public int[] longestSpecialPath(int[][] edges, int[] values) {
        int n = values.length;
        int maxValue = 0;
        for (int v : values) maxValue = Math.max(maxValue, v);
        
        graph = new ArrayList<>();
        for (int i = 0; i < n; i++) graph.add(new ArrayList<>());
        
        for (int[] e : edges) {
            graph.get(e[0]).add(new int[]{e[1], e[2]});
            graph.get(e[1]).add(new int[]{e[0], e[2]});
        }
        
        visited = new boolean[n];
        used = new boolean[maxValue + 1];
        next = new int[n][2];
        prev = new int[n];
        result[0] = 0;
        result[1] = 1;
        
        used[values[0]] = true;
        visited[0] = true;
        process(values, 0, 0, 1, 0, -1);
        
        return result;
    }
    
    private void process(int[] values, int node, int len, int count, int start, int repeat) {
        if (len > result[0]) {
            result[0] = len;
            result[1] = count;
        } else if (len == result[0]) {
            result[1] = Math.min(result[1], count);
        }
        
        Map<Integer, List<int[]>> updates = new HashMap<>();
        
        for (int[] edge : graph.get(node)) {
            int nextNode = edge[0];
            int weight = edge[1];
            
            if (visited[nextNode]) continue;
            
            visited[nextNode] = true;
            next[node] = new int[]{nextNode, weight};
            prev[nextNode] = node;
            
            int val = values[nextNode];
            
            if (!used[val]) {
                used[val] = true;
                process(values, nextNode, len + weight, count + 1, start, repeat);
                used[val] = false;
            } else if (used[val] && repeat == -1) {
                process(values, nextNode, len + weight, count + 1, start, val);
            } else {
                if (!updates.containsKey(val)) updates.put(val, new ArrayList<>());
                updates.get(val).add(edge);
            }
            
            visited[nextNode] = false;
        }
        
        int originalStart = start;
        int originalLen = len;
        int originalRepeat = repeat;
        int originalCount = count;
        
        for (Map.Entry<Integer, List<int[]>> entry : updates.entrySet()) {
            int val = entry.getKey();
            
            while (true) {
                len -= next[start][1];
                count--;
                
                if (values[start] == repeat) {
                    repeat = val;
                    start = next[start][0];
                    break;
                }
                
                if (values[start] == val) {
                    start = next[start][0];
                    break;
                }
                
                used[values[start]] = false;
                start = next[start][0];
            }
            
            for (int[] edge : entry.getValue()) {
                int nextNode = edge[0];
                int weight = edge[1];
                
                visited[nextNode] = true;
                next[node] = new int[]{nextNode, weight};
                prev[nextNode] = node;
                
                process(values, nextNode, len + weight, count + 1, start, repeat);
                
                visited[nextNode] = false;
            }
            
            while (start != originalStart) {
                start = prev[start];
                used[values[start]] = true;
            }
            
            len = originalLen;
            repeat = originalRepeat;
            count = originalCount;
        }
    }
}
