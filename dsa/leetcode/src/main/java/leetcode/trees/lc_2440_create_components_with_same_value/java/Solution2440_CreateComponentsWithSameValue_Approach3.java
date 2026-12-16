package leetcode.trees.lc_2440_create_components_with_same_value.java;

// Problem: Create Components With Same Value
// Approach 3/3: Java | Simple | DFS
// Source: https://leetcode.com/problems/create-components-with-same-value/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2440 - Create Components With Same Value (Hard)
 *
 * There is an undirected tree with n nodes labeled from 0 to n - 1.
 *
 * You are given a 0-indexed integer array nums of length n where nums[i] represents the value of the i^th
 * node. You are also given a 2D integer array edges of length n - 1 where edges[i] = [a_i, b_i] indicates
 * that there is an edge between nodes a_i and b_i in the tree.
 *
 * You are allowed to delete some edges, splitting the tree into multiple connected components. Let the
 * value of a component be the sum of all nums[i] for which node i is in the component.
 *
 * Return the maximum number of edges you can delete, such that every connected component in the tree has
 * the same value.
 *
 * Example 1:
 *
 * Input: nums = [6,2,2,2,6], edges = [[0,1],[1,2],[1,3],[3,4]]
 * Output: 2
 * Explanation: The above figure shows how we can delete the edges [0,1] and [3,4]. The created components
 * are nodes [0], [1,2,3] and [4]. The sum of the values in each component equals 6. It can be proven that
 * no better deletion exists, so the answer is 2.
 *
 * Example 2:
 *
 * Input: nums = [2], edges = []
 * Output: 0
 * Explanation: There are no edges to be deleted.
 *
 * Constraints:
 *
 * - 1 <= n <= 2 * 10^4
 *
 * - nums.length == n
 *
 * - 1 <= nums[i] <= 50
 *
 * - edges.length == n - 1
 *
 * - edges[i].length == 2
 *
 * - 0 <= edges[i][0], edges[i][1] <= n - 1
 *
 * - edges represents a valid tree.
 */
public class Solution2440_CreateComponentsWithSameValue_Approach3 {
    public int componentValue(int[] nums, int[][] edges) {
        List<List<Integer>> adj=new ArrayList<>();
        for(int i=0;i<nums.length;i++)
            adj.add(new ArrayList<>());
        for(int edge[]:edges){
            adj.get(edge[0]).add(edge[1]);
            adj.get(edge[1]).add(edge[0]);
        }
        
        int total=0;
        for(Integer it:nums)
            total+=it;
        for(int k=nums.length;k>=1;k--){
            if(total%k!=0)
                continue;
            int target=total/k;
            int visited[]=new int[nums.length];
            if(dfs(adj,0,visited,nums,target)==0){
                //max k components can be created by removing k-1 edges;
                return k-1;
            }
        }
        return 0;
    }
    public int dfs(List<List<Integer>> adj,int V,int visited[],int nums[],int target){
        int sum=nums[V];
        visited[V]=1;
        for(Integer it:adj.get(V)){
            if(visited[it]==0){
                int val=dfs(adj,it,visited,nums,target);
                if(val==-1)
                    return val;//Not possible as one compoennts value is greater that target;
                    //Sum will be case node 2
                sum+=val;
            }
        }
        if(sum==target)
            return 0;//Created a new component;//Case node 4
        else if(sum<target)
            return sum;//node 3 with value 2, it will be used by parent
        else
            return -1; 
    }
}
