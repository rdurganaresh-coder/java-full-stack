package leetcode.trees.lc_1469_find_all_the_lonely_nodes.java;

// Problem: Find All The Lonely Nodes
// Approach 2/2: Official Editorial #2
// Source: https://leetcode.com/problems/find-all-the-lonely-nodes/

import java.util.*;

public class Solution1469_FindAllTheLonelyNodes_Approach2 {
    public List<Integer> getLonelyNodes(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        
        Queue<Pair<TreeNode, Boolean>> q = new LinkedList<>();
        q.add(new Pair(root, false));

        while (!q.isEmpty()) {
            Pair<TreeNode, Boolean> qFront = q.remove();
            
            TreeNode currNode = qFront.getKey();
            Boolean isLonely = qFront.getValue();

            if (isLonely) {
                ans.add(currNode.val);
            }
            
            if (currNode.right != null) {
                q.add(new Pair(currNode.right, currNode.left == null));
            }

            if (currNode.left != null) {
                q.add(new Pair(currNode.left, currNode.right == null));
            }
        }
        
        return ans;
    }
}
