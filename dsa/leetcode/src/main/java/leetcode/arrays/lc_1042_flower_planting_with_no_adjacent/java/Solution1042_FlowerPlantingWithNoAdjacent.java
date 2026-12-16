package leetcode.arrays.lc_1042_flower_planting_with_no_adjacent.java;

// Problem: Flower Planting With No Adjacent
// Approach 1/1: Greedy || Better than BFS/DFS||Java
// Source: https://leetcode.com/problems/flower-planting-with-no-adjacent/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1042 - Flower Planting With No Adjacent (Medium)
 *
 * You have n gardens, labeled from 1 to n, and an array paths where paths[i] = [x_i, y_i] describes a
 * bidirectional path between garden x_i to garden y_i. In each garden, you want to plant one of 4 types of
 * flowers.
 *
 * All gardens have at most 3 paths coming into or leaving it.
 *
 * Your task is to choose a flower type for each garden such that, for any two gardens connected by a path,
 * they have different types of flowers.
 *
 * Return any such a choice as an array answer, where answer[i] is the type of flower planted in the
 * (i+1)^th garden. The flower types are denoted 1, 2, 3, or 4. It is guaranteed an answer exists.
 *
 * Example 1:
 *
 * Input: n = 3, paths = [[1,2],[2,3],[3,1]]
 * Output: [1,2,3]
 * Explanation:
 * Gardens 1 and 2 have different types.
 * Gardens 2 and 3 have different types.
 * Gardens 3 and 1 have different types.
 * Hence, [1,2,3] is a valid answer. Other valid answers include [1,2,4], [1,4,2], and [3,2,1].
 *
 * Example 2:
 *
 * Input: n = 4, paths = [[1,2],[3,4]]
 * Output: [1,2,1,2]
 *
 * Example 3:
 *
 * Input: n = 4, paths = [[1,2],[2,3],[3,4],[4,1],[1,3],[2,4]]
 * Output: [1,2,3,4]
 *
 * Constraints:
 *
 * - 1 <= n <= 10^4
 *
 * - 0 <= paths.length <= 2 * 10^4
 *
 * - paths[i].length == 2
 *
 * - 1 <= x_i, y_i <= n
 *
 * - x_i != y_i
 *
 * - Every garden has at most 3 paths coming into or leaving it.
 */
public class Solution1042_FlowerPlantingWithNoAdjacent {
    public int[] gardenNoAdj(int n, int[][] paths) {
        //build the graph
        ArrayList<ArrayList<Integer>> al =new ArrayList<>();
        for(int i=0;i<n;i++){
            al.add(new ArrayList<>());
        }
        for(int[] path:paths){
            int a = path[0]-1;
            int b =path[1]-1;
            al.get(a).add(b);
            al.get(b).add(a);
        }
        int [] marked = new int[n];
        for(int i=0;i<n;i++){ // loop through each garden and get what colors 
            int []used = new int[5];//check what other gardens are been flowered
            for(int node:al.get(i)){
                if(marked[node]!=0){
                    used[marked[node]]=1;
                }
            }
            for(int col=1;col<=4;col++){//assign the nearest unflowered type
                if(used[col]==0){
                    marked[i]=col;
                    break;
                }
            }
        }
        return marked;
    }
}
