package leetcode.trees.lc_2049_count_nodes_with_the_highest_score.java;

// Problem: Count Nodes With the Highest Score
// Approach 2/2: From brute force to optimized code
// Source: https://leetcode.com/problems/count-nodes-with-the-highest-score/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #2049 - Count Nodes With the Highest Score (Medium)
 *
 * There is a binary tree rooted at 0 consisting of n nodes. The nodes are labeled from 0 to n - 1. You are
 * given a 0-indexed integer array parents representing the tree, where parents[i] is the parent of node i.
 * Since node 0 is the root, parents[0] == -1.
 *
 * Each node has a score. To find the score of a node, consider if the node and the edges connected to it
 * were removed. The tree would become one or more non-empty subtrees. The size of a subtree is the number
 * of the nodes in it. The score of the node is the product of the sizes of all those subtrees.
 *
 * Return the number of nodes that have the highest score.
 *
 * Example 1:
 *
 * Input: parents = [-1,2,0,2,0]
 * Output: 3
 * Explanation:
 * - The score of node 0 is: 3 * 1 = 3
 * - The score of node 1 is: 4 = 4
 * - The score of node 2 is: 1 * 1 * 2 = 2
 * - The score of node 3 is: 4 = 4
 * - The score of node 4 is: 4 = 4
 * The highest score is 4, and three nodes (node 1, node 3, and node 4) have the highest score.
 *
 * Example 2:
 *
 * Input: parents = [-1,2,0]
 * Output: 2
 * Explanation:
 * - The score of node 0 is: 2 = 2
 * - The score of node 1 is: 2 = 2
 * - The score of node 2 is: 1 * 1 = 1
 * The highest score is 2, and two nodes (node 0 and node 1) have the highest score.
 *
 * Constraints:
 *
 * - n == parents.length
 *
 * - 2 <= n <= 10^5
 *
 * - parents[0] == -1
 *
 * - 0 <= parents[i] <= n - 1 for i != 0
 *
 * - parents represents a valid binary tree.
 */
public class Solution2049_CountNodesWithTheHighestScore_Approach2 {
    class TreeNode{
        int val;
        TreeNode left;
        TreeNode right;
        TreeNode(int val){
            this.val=val;
            this.left=left;
            this.right=right;
        }
    }
    public int size(TreeNode root){
        if(root==null) return 0;
        else return 1+size(root.left)+size(root.right);
    }
    Map<Long,Integer> mp1=new HashMap<>();
    public void f(TreeNode root,int n){
        if(root==null) return;
        if(root.left==null && root.right==null){
            mp1.put((long)n-1,mp1.getOrDefault((long)n-1,0)+1);
            return;
        }
        int s1=size(root.left);
        int s2=size(root.right);
        int rem=n-s1-s2-1;
        long pro=1;
        if(s1!=0) pro*=s1;
        if(s2!=0) pro*=s2;
        if(rem!=0) pro*=rem;
        mp1.put(pro,mp1.getOrDefault(pro,0)+1);
        f(root.left,n);
        f(root.right,n);
    }
    public int countHighestScoreNodes(int[] par) {
        int n=par.length;
        TreeNode root=new TreeNode(0);
        Map<Integer,List<Integer>> mp=new HashMap<>();
        for(int i=1;i<n;i++){
            if(!mp.containsKey(par[i])){
                List<Integer> l=new ArrayList<>();
                l.add(i);
                mp.put(par[i],l);
            }
            else{
                List<Integer> l=mp.get(par[i]);
                l.add(i);
                mp.put(par[i],l);
            }
        }
        TreeNode newRoot=root;
        Queue<TreeNode> q=new LinkedList<>();
        q.add(root);
        while(!q.isEmpty()){
            TreeNode x=q.poll();
            if(mp.containsKey(x.val)){
                List<Integer> l=mp.get(x.val);
                if(l.size()==1){
                    x.left=new TreeNode(l.get(0));
                    q.add(x.left);
                }
                else if(l.size()==2){
                    x.left=new TreeNode(l.get(0));
                    x.right=new TreeNode(l.get(1));
                    q.add(x.left);
                    q.add(x.right);
                }
            }            
        }
        long pro=1;
        int l=size(root.left);
        int r=size(root.right);
        if(l!=0) pro*=l;
        if(r!=0) pro*=r;
        mp1.put(pro,mp1.getOrDefault(pro,0)+1);
        f(newRoot.left,n);
        f(newRoot.right,n);
        long max=0;
        int ans=0;
        for(var e:mp1.keySet()){
            if(max<e){
                max=Math.max(max,e);
                ans=mp1.get(e);
            }
        }
        return ans;
    }
}
