package leetcode.trees.lc_2003_smallest_missing_genetic_value_in_each_subtree.java;

// Problem: Smallest Missing Genetic Value in Each Subtree
// Approach 1/2: O(n) | DFS | Tree Traversal
// Source: https://leetcode.com/problems/smallest-missing-genetic-value-in-each-subtree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2003 - Smallest Missing Genetic Value in Each Subtree (Hard)
 *
 * There is a family tree rooted at 0 consisting of n nodes numbered 0 to n - 1. You are given a 0-indexed
 * integer array parents, where parents[i] is the parent for node i. Since node 0 is the root, parents[0] ==
 * -1.
 *
 * There are 10^5 genetic values, each represented by an integer in the inclusive range [1, 10^5]. You are
 * given a 0-indexed integer array nums, where nums[i] is a distinct genetic value for node i.
 *
 * Return an array ans of length n where ans[i] is the smallest genetic value that is missing from the
 * subtree rooted at node i.
 *
 * The subtree rooted at a node x contains node x and all of its descendant nodes.
 *
 * Example 1:
 *
 * Input: parents = [-1,0,0,2], nums = [1,2,3,4]
 * Output: [5,1,1,1]
 * Explanation: The answer for each subtree is calculated as follows:
 * - 0: The subtree contains nodes [0,1,2,3] with values [1,2,3,4]. 5 is the smallest missing value.
 * - 1: The subtree contains only node 1 with value 2. 1 is the smallest missing value.
 * - 2: The subtree contains nodes [2,3] with values [3,4]. 1 is the smallest missing value.
 * - 3: The subtree contains only node 3 with value 4. 1 is the smallest missing value.
 *
 * Example 2:
 *
 * Input: parents = [-1,0,1,0,3,3], nums = [5,4,6,2,1,3]
 * Output: [7,1,1,4,2,1]
 * Explanation: The answer for each subtree is calculated as follows:
 * - 0: The subtree contains nodes [0,1,2,3,4,5] with values [5,4,6,2,1,3]. 7 is the smallest missing value.
 * - 1: The subtree contains nodes [1,2] with values [4,6]. 1 is the smallest missing value.
 * - 2: The subtree contains only node 2 with value 6. 1 is the smallest missing value.
 * - 3: The subtree contains nodes [3,4,5] with values [2,1,3]. 4 is the smallest missing value.
 * - 4: The subtree contains only node 4 with value 1. 2 is the smallest missing value.
 * - 5: The subtree contains only node 5 with value 3. 1 is the smallest missing value.
 *
 * Example 3:
 *
 * Input: parents = [-1,2,3,0,2,4,1], nums = [2,3,4,5,6,7,8]
 * Output: [1,1,1,1,1,1,1]
 * Explanation: The value 1 is missing from all the subtrees.
 *
 * Constraints:
 *
 * - n == parents.length == nums.length
 *
 * - 2 <= n <= 10^5
 *
 * - 0 <= parents[i] <= n - 1 for i != 0
 *
 * - parents[0] == -1
 *
 * - parents represents a valid tree.
 *
 * - 1 <= nums[i] <= 10^5
 *
 * - Each nums[i] is distinct.
 */
public class Solution2003_SmallestMissingGeneticValueInEachSubtree_Approach1 {
    List<List<Integer>> adj;
    int vals[];
    int nums[];
    public void helper(int node, int par , int restrict){
        //base
        vals[nums[node]] = 1;
        for(int neigh : adj.get(node)){
            if(neigh == par) continue;
            if(neigh == restrict) continue;

            helper(neigh, node , -1);
        }
    }
    public int[] smallestMissingValueSubtree(int[] parents, int[] nums) {
        //the nodes not having 1 in there subtree will have 1 as the asnwer for them
        //and the node having 1 as value...for that node i need to find the smallest value which is not present.....and the sibling, child, uncles will have 1 as the answer..only the ancestor of this node will have some other answers....so i need to calculate the answer for that node nad then traverse from that node to the root node  
        vals = new int[(int)1e5+1];
        this.nums = nums;
        int n = nums.length;
        adj = new ArrayList<>();
        for(int i= 0;i < n;i++){
            adj.add(new ArrayList<>());
        }

        for(int i = 1; i < n;i++){
            adj.get(i).add(parents[i]);
            adj.get(parents[i]).add(i);
        }

        //if there is no 1 in the tree then sab ke liye answer 1 hoga
        int node = -1;
        for(int i = 0; i < n;i++){
            if(nums[i] == 1){
                node = i;
                break;
            } 
        }
        int res[] = new int[n];
        if(node == -1){
            Arrays.fill(res , 1);
            return res;
        }

        helper(node , parents[node] , -1);
        int yo = 0;
        for(int i = 1; i < vals.length;i++){
            if(vals[i] == 0) {
                res[node] = i;
                yo = i; //tells us the progress of current values present
                break;
            }
        }
        int child = node;
        node = parents[node];
        while(node != -1){
            helper(node , parents[node] , child);

            while(yo <= (int)1e5 && vals[yo] == 1){
                yo++;
            }

            res[node] = yo;

            child = node;
            node = parents[node];
        }
        for(int i = 0; i < res.length; i++){
            if(res[i] == 0) res[i] = 1;
        }

        return res;
    }
}
