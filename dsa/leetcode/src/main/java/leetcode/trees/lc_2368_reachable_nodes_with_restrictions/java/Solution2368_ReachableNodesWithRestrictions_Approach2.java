package leetcode.trees.lc_2368_reachable_nodes_with_restrictions.java;

// Problem: Reachable Nodes With Restrictions
// Approach 2/2: 🚫🌳 Reachable Nodes in a Tree Using BFS (Avoiding Restricted Nodes)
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
public class Solution2368_ReachableNodesWithRestrictions_Approach2 {
    public int reachableNodes(int n, int[][] edges, int[] restricted) {
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            int v1=edges[i][0];
            int v2=edges[i][1];
            map.get(v1).add(v2);
            map.get(v2).add(v1);
        }
        
        Queue<Integer> q=new LinkedList<>();
        HashSet<Integer> set=new HashSet<>();
        q.add(0);
        HashSet<Integer> restrictedSet = new HashSet<>();
        for(int x : restricted){
            restrictedSet.add(x);
        }
        
        while(!q.isEmpty()){
            int curr=q.poll();
            if(set.contains(curr) || restrictedSet.contains(curr)){
                continue;
            }
            set.add(curr);
            for(int nbrs:map.get(curr)){
                if(!set.contains(nbrs) ){
                   
                    q.add(nbrs);
                    
                }
            }
            

        }
        return set.size();
    }
}
