package leetcode.trees.lc_0449_serialize_and_deserialize_bst.java;

// Problem: Serialize and Deserialize BST
// Approach 1/1: Java || BFS || O(N)
// Source: https://leetcode.com/problems/serialize-and-deserialize-bst/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #449 - Serialize and Deserialize BST (Medium)
 *
 * Serialization is converting a data structure or object into a sequence of bits so that it can be stored
 * in a file or memory buffer, or transmitted across a network connection link to be reconstructed later in
 * the same or another computer environment.
 *
 * Design an algorithm to serialize and deserialize a binary search tree. There is no restriction on how
 * your serialization/deserialization algorithm should work. You need to ensure that a binary search tree
 * can be serialized to a string, and this string can be deserialized to the original tree structure.
 *
 * The encoded string should be as compact as possible.
 *
 * Example 1:
 *
 * Input: root = [2,1,3]
 * Output: [2,1,3]
 *
 * Example 2:
 *
 * Input: root = []
 * Output: []
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^4].
 *
 * - 0 <= Node.val <= 10^4
 *
 * - The input tree is guaranteed to be a binary search tree.
 */
public class Solution0449_SerializeAndDeserializeBst {
    /**
     * Definition for a binary tree node.
     * public class TreeNode {
     *     int val;
     *     TreeNode left;
     *     TreeNode right;
     *     TreeNode(int x) { val = x; }
     * }
     */
    public class Codec {
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            if(root==null)return "#";
            //BFS
            Queue<TreeNode>queue=new LinkedList<>();
            StringBuilder str=new StringBuilder();
            queue.add(root);
            while(!queue.isEmpty()){
                TreeNode cnode=queue.poll();
                if(cnode==null){
                    str.append("# ");
                    continue;
                }
                str.append(cnode.val).append(" ");
                queue.add(cnode.left);
                queue.add(cnode.right);
            }
            return str.toString();
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            if(data==null)return null;
            Queue<TreeNode>queue=new LinkedList<>();
            String[]strarray=data.split(" ");
            if(strarray[0].equals("#"))return null;
            TreeNode root=new TreeNode(Integer.parseInt(strarray[0]));
            queue.add(root);
            int index=1;
            while(!queue.isEmpty()){
                TreeNode cnode=queue.poll();
                // "# " meanse next data item is null
                if(!strarray[index].equals("#")){
                    TreeNode left=new TreeNode(Integer.parseInt(strarray[index]));
                    cnode.left=left;
                    queue.add(left);
                }
                index++;
                if(!strarray[index].equals("#")){
                    TreeNode right=new TreeNode(Integer.parseInt(strarray[index]));
                    cnode.right=right;
                    queue.add(right);
                }
                index++;
            }
            return root;
        }
    }
    
    // Your Codec object will be instantiated and called as such:
    // Codec ser = new Codec();
    // Codec deser = new Codec();
    // String tree = ser.serialize(root);
    // TreeNode ans = deser.deserialize(tree);
    // return ans;
}
