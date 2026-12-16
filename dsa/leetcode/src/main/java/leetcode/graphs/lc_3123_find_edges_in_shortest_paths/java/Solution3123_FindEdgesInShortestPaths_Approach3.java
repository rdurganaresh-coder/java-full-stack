package leetcode.graphs.lc_3123_find_edges_in_shortest_paths.java;

// Problem: Find Edges in Shortest Paths
// Approach 3/3: BEST SOLUTION , YOU EVER FIND !!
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
public class Solution3123_FindEdgesInShortestPaths_Approach3 {
    class State{
        int u;
        long wt;
        State(int u,long wt){
            this.u=u;
            this.wt=wt;
        }
    }

    List<List<State>> graph;

    public boolean[] findAnswer(int n, int[][] edges) {

        graph=new ArrayList<>();
        for(int i=0;i<n;i++) graph.add(new ArrayList<>());

        for(int e[] : edges){
            int u=e[0];
            int v=e[1];
            int wt=e[2];
            graph.get(u).add(new State(v,wt));
            graph.get(v).add(new State(u,wt));
        }

        long dist1[]=dijkstra(n,0);
        long dist2[]=dijkstra(n,n-1);

        boolean ans[]=new boolean[edges.length];

        int i=0;
        for(int e[] : edges){
            int u=e[0];
            int v=e[1];
            int wt=e[2];

            if(dist1[u] != Long.MAX_VALUE && dist2[v] != Long.MAX_VALUE &&
                            dist1[u] + wt + dist2[v] == dist1[n-1])
            {
                ans[i] = true;
            }
            else if(dist2[u] != Long.MAX_VALUE && dist1[v] != Long.MAX_VALUE &&
                    dist2[u] + wt + dist1[v] == dist1[n-1])
            {
                ans[i] = true;
            }
            i++;
        }
        return ans;     
    }

    long[] dijkstra(int n,int src)
    {
        long dist[]=new long[n];
        Arrays.fill(dist,Long.MAX_VALUE);
        dist[src]=0;

        PriorityQueue<State> pq=new PriorityQueue<>((a,b)->Long.compare(a.wt,b.wt));
        pq.offer(new State(src,0));

        while(!pq.isEmpty())
        {
            State curr=pq.poll();
            int u=curr.u;
            long wt1=curr.wt;

            if(wt1 > dist[u]) continue;

            for(State neigh : graph.get(u)){
                int v=neigh.u;
                long wt2=neigh.wt;

                if(dist[u] != Long.MAX_VALUE && wt1+wt2 < dist[v]){
                    dist[v]=wt1+wt2;
                    pq.offer(new State(v,dist[v]));
                }
            }
        }

        return dist;
    }
}
