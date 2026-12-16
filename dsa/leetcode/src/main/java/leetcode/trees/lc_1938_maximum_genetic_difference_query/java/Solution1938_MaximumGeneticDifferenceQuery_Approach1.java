package leetcode.trees.lc_1938_maximum_genetic_difference_query.java;

// Problem: Maximum Genetic Difference Query
// Approach 1/3: Easy Java Solution using Trie and DFS
// Source: https://leetcode.com/problems/maximum-genetic-difference-query/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1938 - Maximum Genetic Difference Query (Hard)
 *
 * There is a rooted tree consisting of n nodes numbered 0 to n - 1. Each node's number denotes its unique
 * genetic value (i.e. the genetic value of node x is x). The genetic difference between two genetic values
 * is defined as the bitwise-XOR of their values. You are given the integer array parents, where parents[i]
 * is the parent for node i. If node x is the root of the tree, then parents[x] == -1.
 *
 * You are also given the array queries where queries[i] = [node_i, val_i]. For each query i, find the
 * maximum genetic difference between val_i and p_i, where p_i is the genetic value of any node that is on
 * the path between node_i and the root (including node_i and the root). More formally, you want to maximize
 * val_i XOR p_i.
 *
 * Return an array ans where ans[i] is the answer to the i^th query.
 *
 * Example 1:
 *
 * Input: parents = [-1,0,1,1], queries = [[0,2],[3,2],[2,5]]
 * Output: [2,3,7]
 * Explanation: The queries are processed as follows:
 * - [0,2]: The node with the maximum genetic difference is 0, with a difference of 2 XOR 0 = 2.
 * - [3,2]: The node with the maximum genetic difference is 1, with a difference of 2 XOR 1 = 3.
 * - [2,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
 *
 * Example 2:
 *
 * Input: parents = [3,7,-1,2,0,7,0,2], queries = [[4,6],[1,15],[0,5]]
 * Output: [6,14,7]
 * Explanation: The queries are processed as follows:
 * - [4,6]: The node with the maximum genetic difference is 0, with a difference of 6 XOR 0 = 6.
 * - [1,15]: The node with the maximum genetic difference is 1, with a difference of 15 XOR 1 = 14.
 * - [0,5]: The node with the maximum genetic difference is 2, with a difference of 5 XOR 2 = 7.
 *
 * Constraints:
 *
 * - 2 <= parents.length <= 10^5
 *
 * - 0 <= parents[i] <= parents.length - 1 for every node i that is not the root.
 *
 * - parents[root] == -1
 *
 * - 1 <= queries.length <= 3 * 10^4
 *
 * - 0 <= node_i <= parents.length - 1
 *
 * - 0 <= val_i <= 2 * 10^5
 */
public class Solution1938_MaximumGeneticDifferenceQuery_Approach1 {
    class Trie{
        int val;
        Trie[] child;
        int ct;

        public Trie(){
            this.val = -1;
            this.child = new Trie[2];
            this.ct = 0;
        }
    }

    Trie root;

    private void add(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;

            if(node.child[bit] == null){
                node.child[bit] = new Trie();
            }
 
            node = node.child[bit];
            node.ct++;
        }

        node.val = val;
    }

    private void remove(int val){
        Trie node = root;
    
        for(int i = 31; i >= 0; i--){
            int bit = (val >> i) & 1;

            node.child[bit].ct--;

            if(node.child[bit].ct == 0){
                node.child[bit] = null;
                break;
            }
            
            node = node.child[bit];
        }
    }

    private int getMax(int val){
        Trie node = root;

        for(int i = 31;i >= 0;i--){
            int bit = (val >> i) & 1;
            int invBit = (bit == 0) ? 1 : 0;

            if(node.child[invBit] != null){
                node = node.child[invBit];
            }
            else{
                node = node.child[bit];
            }
        }

        return node.val;
    }

    private void dfs(HashMap<Integer, List<int[]>> QueryMap, HashMap<Integer, List<Integer>> adj, int[] ans, int node){
        add(node);

        for(int[] it : QueryMap.getOrDefault(node, new ArrayList<>())){
            ans[it[0]] = it[1] ^ getMax(it[1]);
        }

        for(int it : adj.getOrDefault(node, new ArrayList<>())){
            dfs(QueryMap, adj, ans, it);
        }

        remove(node);
    }

    public int[] maxGeneticDifference(int[] parents, int[][] queries) {
        root = new Trie();

        HashMap<Integer, List<int[]>> QueryMap = new HashMap<>();
        HashMap<Integer, List<Integer>> adj = new HashMap<>();

        for(int i = 0;i < parents.length;i++){
            adj.computeIfAbsent(parents[i], k -> new ArrayList<>()).add(i);
        }

        for(int i = 0;i < queries.length;i++){
            QueryMap.computeIfAbsent(queries[i][0], k-> new ArrayList<>()).add(new int[]{i, queries[i][1]});
        }

        int[] ans = new int[queries.length];

        for(int i = 0;i < parents.length;i++){
            if(parents[i] == -1){
                dfs(QueryMap, adj, ans, i);
            }
        }

        return ans;
    }
}
