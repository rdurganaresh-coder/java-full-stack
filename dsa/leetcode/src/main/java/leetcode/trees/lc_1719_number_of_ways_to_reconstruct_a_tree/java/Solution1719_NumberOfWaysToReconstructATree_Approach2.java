package leetcode.trees.lc_1719_number_of_ways_to_reconstruct_a_tree.java;

// Problem: Number Of Ways To Reconstruct A Tree
// Approach 2/2: Easy Approach and Easy to Understand (Beginner Friendly)😊😊
// Source: https://leetcode.com/problems/number-of-ways-to-reconstruct-a-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1719 - Number Of Ways To Reconstruct A Tree (Hard)
 *
 * You are given an array pairs, where pairs[i] = [x_i, y_i], and:
 *
 * - There are no duplicates.
 *
 * - x_i < y_i
 *
 * Let ways be the number of rooted trees that satisfy the following conditions:
 *
 * - The tree consists of nodes whose values appeared in pairs.
 *
 * - A pair [x_i, y_i] exists in pairs if and only if x_i is an ancestor of y_i or y_i is an ancestor of x_i.
 *
 * - Note: the tree does not have to be a binary tree.
 *
 * Two ways are considered to be different if there is at least one node that has different parents in both ways.
 *
 * Return:
 *
 * - 0 if ways == 0
 *
 * - 1 if ways == 1
 *
 * - 2 if ways > 1
 *
 * A rooted tree is a tree that has a single root node, and all edges are oriented to be outgoing from the root.
 *
 * An ancestor of a node is any node on the path from the root to that node (excluding the node itself). The
 * root has no ancestors.
 *
 * Example 1:
 *
 * Input: pairs = [[1,2],[2,3]]
 * Output: 1
 * Explanation: There is exactly one valid rooted tree, which is shown in the above figure.
 *
 * Example 2:
 *
 * Input: pairs = [[1,2],[2,3],[1,3]]
 * Output: 2
 * Explanation: There are multiple valid rooted trees. Three of them are shown in the above figures.
 *
 * Example 3:
 *
 * Input: pairs = [[1,2],[2,3],[2,4],[1,5]]
 * Output: 0
 * Explanation: There are no valid rooted trees.
 *
 * Constraints:
 *
 * - 1 <= pairs.length <= 10^5
 *
 * - 1 <= x_i < y_i <= 500
 *
 * - The elements in pairs are unique.
 */
public class Solution1719_NumberOfWaysToReconstructATree_Approach2 {
    public int checkWays(int[][] pairs) {
        System.out.println(pairs.length);
        HashMap<Integer, Set<Integer>> map = new HashMap<>();
        HashMap<Integer, Integer> prt = new HashMap<>();
        sum = 0;
        
        for(int[] pair:pairs){
            if(!map.containsKey(pair[0])){
                map.put(pair[0], new HashSet<>());
                prt.put(pair[0], pair[0]);
            }
            if(!map.containsKey(pair[1])){
                map.put(pair[1], new HashSet<>());
                prt.put(pair[1], pair[1]);
            }
            map.get(pair[0]).add(pair[1]);
            map.get(pair[1]).add(pair[0]);
        }

        HashMap<Integer, ArrayList<Integer>> adj = new HashMap<>();
        int root = -1;
        while(!map.isEmpty()){
            int ele = -1;
            int sz = -1;
            for(int ky: map.keySet()){
                if(sz < map.get(ky).size()){
                    sz = map.get(ky).size();
                    ele = ky;
                }
            }
            if(root == -1) {
                root = ele;
                if(sz != prt.size()-1) return 0;
            }
            
            if(!adj.containsKey(ele)) adj.put(ele, new ArrayList<>());
            if(ele != prt.get(ele)){
                adj.get(prt.get(ele)).add(ele);
            }

            for(int num: map.get(ele)){
                prt.replace(num, ele);
                map.get(num).remove(ele);
            }

            map.remove(ele);
        }

        validity(adj, root, 0);
        if(sum != pairs.length) return 0;
        
        for(ArrayList<Integer> ele: adj.values()){
            if(ele.size() == 1) return 2;
        }
        
        return 1;
    }
    
    int sum;
    public void validity(HashMap<Integer, ArrayList<Integer>> map, int node, int cnt){
        for(int nxt: map.get(node)){
            validity(map, nxt, cnt+1);
        }
        
        sum += cnt;
    }
}
