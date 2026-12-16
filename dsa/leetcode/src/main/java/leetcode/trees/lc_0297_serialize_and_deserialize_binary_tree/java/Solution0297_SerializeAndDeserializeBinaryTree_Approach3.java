package leetcode.trees.lc_0297_serialize_and_deserialize_binary_tree.java;

// Problem: Serialize and Deserialize Binary Tree
// Approach 3/3: NeetCode Optimal Java
// Source: https://leetcode.com/problems/serialize-and-deserialize-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #297 - Serialize and Deserialize Binary Tree (Hard)
 *
 * Serialization is the process of converting a data structure or object into a sequence of bits so that it
 * can be stored in a file or memory buffer, or transmitted across a network connection link to be
 * reconstructed later in the same or another computer environment.
 *
 * Design an algorithm to serialize and deserialize a binary tree. There is no restriction on how your
 * serialization/deserialization algorithm should work. You just need to ensure that a binary tree can be
 * serialized to a string and this string can be deserialized to the original tree structure.
 *
 * Clarification: The input/output format is the same as how LeetCode serializes a binary tree. You do not
 * necessarily need to follow this format, so please be creative and come up with different approaches
 * yourself.
 *
 * Example 1:
 *
 * Input: root = [1,2,3,null,null,4,5]
 * Output: [1,2,3,null,null,4,5]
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
 * - -1000 <= Node.val <= 1000
 */
public class Solution0297_SerializeAndDeserializeBinaryTree_Approach3 {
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
    
        private int i;
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            List<String> list = new ArrayList<>();
            serializeDFS(root, list);
    
            return String.join(",", list);
        }
    
        private void serializeDFS(TreeNode root, List<String> list) {
            if (root == null) {
                list.add("N");
                return;
            }
            list.add(String.valueOf(root.val));
            serializeDFS(root.left, list);
            serializeDFS(root.right, list);
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] tokens = data.split(",");
            return deserializeDFS(tokens);
        }
    
        private TreeNode deserializeDFS(String[] tokens) {
            String token = tokens[this.i];
            if (token.equals("N")) {
                this.i++;
                return null;
            }
            var node = new TreeNode(Integer.parseInt(token));
            this.i++;
            node.left = deserializeDFS(tokens);
            node.right = deserializeDFS(tokens);
            return node;
        }
    }
    // Your Codec object will be instantiated and called as such:
    // Codec ser = new Codec();
    // Codec deser = new Codec();
    // TreeNode ans = deser.deserialize(ser.serialize(root));
}
