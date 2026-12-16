package leetcode.graphs.lc_3123_find_edges_in_shortest_paths.java;

// Problem: Find Edges in Shortest Paths
// Approach 2/3: java solution || Dijkstra Algorithm 
// Source: https://leetcode.com/problems/find-edges-in-shortest-paths/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #3123 - Find Edges in Shortest Paths (Hard)
 *
 * You are given an undirected weighted graph of n nodes numbered from 0 to n - 1. The graph consists of m
 * edges represented by a 2D array edges, where edges[i] = [a_i, b_i, w_i] indicates that there is an edge
 * between nodes a_i and b_i with weight w_i.
 *
 * Consider all the shortest paths from node 0 to node n - 1 in the graph. You need to find a boolean array
 * answer where answer[i] is true if the edge edges[i] is part of at least one shortest path. Otherwise,
 * answer[i] is false.
 *
 * Return the array answer.
 *
 * Note that the graph may not be connected.
 *
 * Example 1:
 *
 * Input: n = 6, edges = [[0,1,4],[0,2,1],[1,3,2],[1,4,3],[1,5,1],[2,3,1],[3,5,3],[4,5,2]]
 *
 * Output: [true,true,true,false,true,true,true,false]
 *
 * Explanation:
 *
 * The following are all the shortest paths between nodes 0 and 5:
 *
 * - The path 0 -> 1 -> 5: The sum of weights is 4 + 1 = 5.
 *
 * - The path 0 -> 2 -> 3 -> 5: The sum of weights is 1 + 1 + 3 = 5.
 *
 * - The path 0 -> 2 -> 3 -> 1 -> 5: The sum of weights is 1 + 1 + 2 + 1 = 5.
 *
 * Example 2:
 *
 * Input: n = 4, edges = [[2,0,1],[0,1,1],[0,3,4],[3,2,2]]
 *
 * Output: [true,false,false,true]
 *
 * Explanation:
 *
 * There is one shortest path between nodes 0 and 3, which is the path 0 -> 2 -> 3 with the sum of weights 1
 * + 2 = 3.
 *
 * Constraints:
 *
 * - 2 <= n <= 5 * 10^4
 *
 * - m == edges.length
 *
 * - 1 <= m <= min(5 * 10^4, n * (n - 1) / 2)
 *
 * - 0 <= a_i, b_i < n
 *
 * - a_i != b_i
 *
 * - 1 <= w_i <= 10^5
 *
 * - There are no repeated edges.
 */
public class Solution3123_FindEdgesInShortestPaths_Approach2 {
    public class Pair{
        int vtx;
        int cost;
        public Pair(int vtx, int cost){
            this.vtx = vtx;
            this.cost = cost;
        }
    }
    public boolean[] findAnswer(int n, int[][] edges) {
        HashMap<Integer,HashMap<Integer,Integer>> map = new HashMap<>();
        for(int i = 0; i<n; i++){
            map.put(i,new HashMap<>());
        }
        for(int[] arr : edges){
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];
            map.get(a).put(b,c);
            map.get(b).put(a,c);
        }

        int[] start = dijkstra(map,0);
        int[] end = dijkstra(map,n-1);

        boolean[] ans = new boolean[edges.length];
        int i = 0;
        for(int[] arr : edges){
            int a = arr[0];
            int b = arr[1];
            int c = arr[2];
            if(start[a] + end[b]+c == start[n-1]){
                ans[i] = true;
            }
            if(start[b] + c + end[a] == start[n-1]){
                ans[i] = true;
            }
            i++;
        }
        return ans;
    }
    public int[] dijkstra(HashMap<Integer,HashMap<Integer,Integer>> map, int src){
        PriorityQueue<Pair> pq = new PriorityQueue<>(new Comparator<Pair>(){
            @Override
            public int compare(Pair o1, Pair o2){
                return o1.cost - o2.cost;
            }
        });

        pq.add(new Pair(src,0));
        int[] dis = new int[map.size()];
        Arrays.fill(dis,(int)(1e9));
        dis[src] = 0;
        while(!pq.isEmpty()){
            Pair rv = pq.poll();
            int vtx = rv.vtx;
            int cost = rv.cost;
            for(int nbrs : map.get(vtx).keySet()){
                int c = map.get(vtx).get(nbrs) + cost;
                if(c < dis[nbrs]){
                    dis[nbrs] = c;
                    pq.add(new Pair(nbrs,c));
                }
            }
        }
        return dis;
    }
}
