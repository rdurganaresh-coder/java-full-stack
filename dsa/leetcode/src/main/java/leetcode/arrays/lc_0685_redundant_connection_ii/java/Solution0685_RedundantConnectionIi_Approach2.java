package leetcode.arrays.lc_0685_redundant_connection_ii.java;

// Problem: Redundant Connection II
// Approach 2/3: 🔗 Redundant Directed Connection | Detect Cycle & Two-Parent Conflict using DSU (Union-Find)
// Source: https://leetcode.com/problems/redundant-connection-ii/

import java.util.*;

class DSU{
    static int par[];
    static int rank[];
    public DSU(int n){
        par=new int[n+1];
        rank=new int[n+1];
        for(int i=0;i<=n;i++){
            par[i]=i;
        }
    }
    public static int find(int x){
        if(par[x]!=x){
            par[x]=find(par[x]);
        }
        return par[x];
    }
    public static boolean union(int x,int y){
        int root1=find(x);
        int root2=find(y);
        if(root1==root2){
            return false;
        }
        if (rank[root1] < rank[root2]) {
            par[root1] = root2;
        } 
        else if (rank[root1] > rank[root2]) {
            par[root2] = root1;
        } 
        else {
            par[root2] = root1;
            rank[root1]++;
        }
       
        return true;
    }
}
/**
 * [PROBLEM STATEMENT]
 * #685 - Redundant Connection II (Hard)
 *
 * In this problem, a rooted tree is a directed graph such that, there is exactly one node (the root) for
 * which all other nodes are descendants of this node, plus every node has exactly one parent, except for
 * the root node which has no parents.
 *
 * The given input is a directed graph that started as a rooted tree with n nodes (with distinct values from
 * 1 to n), with one additional directed edge added. The added edge has two different vertices chosen from 1
 * to n, and was not an edge that already existed.
 *
 * The resulting graph is given as a 2D-array of edges. Each element of edges is a pair [u_i, v_i] that
 * represents a directed edge connecting nodes u_i and v_i, where u_i is a parent of child v_i.
 *
 * Return an edge that can be removed so that the resulting graph is a rooted tree of n nodes. If there are
 * multiple answers, return the answer that occurs last in the given 2D-array.
 *
 * Example 1:
 *
 * Input: edges = [[1,2],[1,3],[2,3]]
 * Output: [2,3]
 *
 * Example 2:
 *
 * Input: edges = [[1,2],[2,3],[3,4],[4,1],[1,5]]
 * Output: [4,1]
 *
 * Constraints:
 *
 * - n == edges.length
 *
 * - 3 <= n <= 1000
 *
 * - edges[i].length == 2
 *
 * - 1 <= u_i, v_i <= n
 *
 * - u_i != v_i
 */
public class Solution0685_RedundantConnectionIi_Approach2 {
    public int[] findRedundantDirectedConnection(int[][] edges) {
        int n=edges.length;
        int v=0;
        for(int i=0;i<n;i++){
            v=Math.max(v,Math.max(edges[i][0],edges[i][1]));
        }
        HashMap<Integer,ArrayList<Integer>> map=new HashMap<>();
        for(int i=1;i<=v;i++){
            map.put(i,new ArrayList<>());
        }
        for(int i=0;i<edges.length;i++){
            map.get(edges[i][1]).add(edges[i][0]);
        }
        System.out.println(map);

        DSU dsu=new DSU(v);
        int first[]=new int[2];
        int sec[]=new int[2];
        int ind=0;
        for(ind=0;ind<edges.length;ind++){
            if(map.get(edges[ind][1]).size()>1){
                first=edges[ind];
                break;
            }
        }
        int skip=0;
        for(int i=ind+1;i<edges.length;i++){
            if(map.get(edges[i][1]).size()>1){
                sec=edges[i];
                skip=edges[i][1];
                edges[i][1]=0;
                break;
            }
        }
        for(int i=0;i<n;i++){
            if(edges[i][1]==0){
                continue;
            }
            if(!dsu.union(edges[i][0],edges[i][1])){
                if(first[0]==0 && first[1]==0){
                    return edges[i];
                }
                return first;
            }
        }
       sec[1]=skip;
       return sec; 
    }
}
