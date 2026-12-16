package leetcode.trees.lc_2368_reachable_nodes_with_restrictions.java;

// Problem: Reachable Nodes With Restrictions
// Approach 1/2: Easy DFS Solution Using HashSet to Handle Restricted Nodes
// Source: https://leetcode.com/problems/reachable-nodes-with-restrictions/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2368 - Reachable Nodes With Restrictions (Medium)
 *
 * There is an undirected tree with n nodes labeled from 0 to n - 1 and n - 1 edges.
 *
 * You are given a 2D integer array edges of length n - 1 where edges[i] = [a_i, b_i] indicates that there
 * is an edge between nodes a_i and b_i in the tree. You are also given an integer array restricted which
 * represents restricted nodes.
 *
 * Return the maximum number of nodes you can reach from node 0 without visiting a restricted node.
 *
 * Note that node 0 will not be a restricted node.
 *
 * Example 1:
 *
 * Input: n = 7, edges = [[0,1],[1,2],[3,1],[4,0],[0,5],[5,6]], restricted = [4,5]
 * Output: 4
 * Explanation: The diagram above shows the tree.
 * We have that [0,1,2,3] are the only nodes that can be reached from node 0 without visiting a restricted node.
 *
 * Example 2:
 *
 * Input: n = 7, edges = [[0,1],[0,2],[0,5],[0,4],[3,2],[6,5]], restricted = [4,2,1]
 * Output: 3
 * Explanation: The diagram above shows the tree.
 * We have that [0,5,6] are the only nodes that can be reached from node 0 without visiting a restricted node.
 *
 * Constraints:
 *
 * - 2 <= n <= 10^5
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 0 <= a_i, b_i < n
 *
 * - a_i != b_i
 *
 * - edges represents a valid tree.
 *
 * - 1 <= restricted.length < n
 *
 * - 1 <= restricted[i] < n
 *
 * - All the values of restricted are unique.
 */
public class Solution2368_ReachableNodesWithRestrictions_Approach1 {
    public int reachableNodes(int n, int[][] edges, int[] r) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            map.get(edges[i][0]).add(edges[i][1]);
            map.get(edges[i][1]).add(edges[i][0]);
        }
        System.out.println(map);
        boolean vis[]=new boolean[n];
        HashSet<Integer>res=new HashSet<>();
        for(int i=0;i<r.length;i++){
            res.add(r[i]);
        }   
        dfs(0,map,vis,res);
        int cnt=0;
        for(int i=0;i<n;i++){
            if(vis[i]){
                cnt++;
                System.out.println(i);
            }
        }
        return cnt;
    }
    public static void dfs(int src,HashMap<Integer,ArrayList<Integer>> map,boolean vis[],HashSet<Integer>res){
        vis[src]=true;
        for(int nbrs:map.get(src)){
            if(!vis[nbrs]){
                if(!res.contains(nbrs)){
                    dfs(nbrs,map,vis,res);
                }
            }
        }
    }
}
