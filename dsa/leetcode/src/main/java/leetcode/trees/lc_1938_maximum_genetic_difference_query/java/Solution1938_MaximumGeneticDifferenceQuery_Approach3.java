package leetcode.trees.lc_1938_maximum_genetic_difference_query.java;

// Problem: Maximum Genetic Difference Query
// Approach 3/3: Java BitTree Solution
// Source: https://leetcode.com/problems/maximum-genetic-difference-query/

import java.util.*;

class BitTrie{
    BitTrie bit[];
    int cnt;
    BitTrie(){
        cnt = 0;
        bit = new BitTrie[2];
    }
    public void addNum(int n){
        BitTrie curr = this;
        for(int i = 30; i >= 0; i--){
            int r = (n&(1<<i)) == 0? 0 : 1;
            if(curr.bit[r] == null)    curr.bit[r] = new BitTrie();
            curr = curr.bit[r];
            curr.cnt++;
        }
    }
    public void removeNum(int n){
        BitTrie curr = this;
        for(int i = 30; i >= 0; i--){
            int r = (n&(1<<i)) == 0? 0 : 1;
            curr = curr.bit[r];
            curr.cnt--;
        }
    }
}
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
public class Solution1938_MaximumGeneticDifferenceQuery_Approach3 {
    public int[] maxGeneticDifference(int[] parents, int[][] queries) {
        Map<Integer, List<int []>> vals = new HashMap<>();
        for(int i = 0; i < queries.length; i++){
            int q[] = queries[i];
            if(!vals.containsKey(q[0]))  vals.put(q[0], new ArrayList<>());
            vals.get(q[0]).add(new int[]{q[1], i});
        }
        Map<Integer, List<Integer>> graph = new HashMap<>();
        int root = -1;
        for(int i = 0; i < parents.length; i++){
            if(parents[i] == -1)    root = i;
            if(!graph.containsKey(parents[i]))   graph.put(parents[i], new ArrayList<>());
            graph.get(parents[i]).add(i);
        }
        BitTrie bt = new BitTrie();
        int res[] = new int[queries.length];
        dfs(bt, vals, root, graph, res);
        return res;
    }
    private void dfs(BitTrie bt, Map<Integer, List<int []>> vals, int curr, Map<Integer, List<Integer>> graph, int res[]){
        bt.addNum(curr);
        if(vals.containsKey(curr)){
            for(int val[]: vals.get(curr)){
                res[val[1]] = getMaxXor(bt, val[0]);
            }
        }
        if(graph.containsKey(curr)){
            for(int child: graph.get(curr)){
                dfs(bt, vals, child, graph, res);
            }
        }
        bt.removeNum(curr);
    }
    private int getMaxXor(BitTrie bt, int val){
        BitTrie curr = bt;
        int num = 0;
        for(int i = 30; i >= 0; i--){
            int r = 1 - ((val&(1<<i)) == 0 ? 0 : 1);
            if(curr.bit[r] != null && curr.bit[r].cnt > 0){
                curr = curr.bit[r];
                num |= (1<<i);
            }else   curr = curr.bit[1 - r];
        }
        return num;
    }
}
