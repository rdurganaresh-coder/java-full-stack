package leetcode.trees.lc_0894_all_possible_full_binary_trees.java;

// Problem: All Possible Full Binary Trees
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/all-possible-full-binary-trees/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #894 - All Possible Full Binary Trees (Medium)
 *
 * Given an integer n, return a list of all possible full binary trees with n nodes. Each node of each tree
 * in the answer must have Node.val == 0.
 *
 * Each element of the answer is the root node of one possible tree. You may return the final list of trees
 * in any order.
 *
 * A full binary tree is a binary tree where each node has exactly 0 or 2 children.
 *
 * Example 1:
 *
 * Input: n = 7
 * Output: [[0,0,0,null,null,0,0,null,null,0,0],[0,0,0,null,null,0,0,0,0],[0,0,0,0,0,0,0],[0,0,0,0,0,null,nu
 * ll,null,null,0,0],[0,0,0,0,0,null,null,0,0]]
 *
 * Example 2:
 *
 * Input: n = 3
 * Output: [[0,0,0]]
 *
 * Constraints:
 *
 * - 1 <= n <= 20
 */
public class Solution0894_AllPossibleFullBinaryTrees_Approach3 {
    HashMap<Integer, List<TreeNode>> memo = new HashMap<>();
    public List<TreeNode> allPossibleFBT(int n) {
        if(n == 0)
            return new ArrayList<TreeNode>();
        if(n == 1)
            return new ArrayList<TreeNode>(Arrays.asList(new TreeNode(0)));
        if(memo.containsKey(n))
            return memo.get(n);

        List<TreeNode> res = new ArrayList<>();
        for(int l = 0; l < n; l++){
            int r = n-1-l;
            List<TreeNode> leftTree = allPossibleFBT(l);
            List<TreeNode> rightTree = allPossibleFBT(r);

            for(TreeNode t1 : leftTree){
                for(TreeNode t2 : rightTree){
                    res.add(new TreeNode(0, t1, t2));
                }
            }
        }
        memo.put(n, res);
        return res;            
    }
}
