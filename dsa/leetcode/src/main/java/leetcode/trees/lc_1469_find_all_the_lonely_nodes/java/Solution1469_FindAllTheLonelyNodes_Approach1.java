package leetcode.trees.lc_1469_find_all_the_lonely_nodes.java;

// Problem: Find All The Lonely Nodes
// Approach 1/2: Official Editorial #1
// Source: https://leetcode.com/problems/find-all-the-lonely-nodes/

import java.util.*;

public class Solution1469_FindAllTheLonelyNodes_Approach1 {
    void DFS(TreeNode root, boolean isLonely, List<Integer> ans) {
        if (root == null) {
            return;
        }
        
        if (isLonely) {
            ans.add(root.val);
        }
        
        DFS(root.left, root.right == null, ans);
        DFS(root.right, root.left == null, ans);
    }
    
    public List<Integer> getLonelyNodes(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        DFS(root, false, ans);

        return ans;
    }
}
