package leetcode.trees.lc_0297_serialize_and_deserialize_binary_tree.java;

// Problem: Serialize and Deserialize Binary Tree
// Approach 2/3: [Animated Video] 100% guarantee understanding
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
public class Solution0297_SerializeAndDeserializeBinaryTree_Approach2 {
    public class Codec {
    
        // Encodes a tree to a single string.
        public String serialize(TreeNode root) {
            List<String> res = new ArrayList<>();
            buildString(root, res);
            return String.join(",", res);
        }
    
        private void buildString(TreeNode node, List<String> res) {
            if (node == null) {
                res.add("N");
            } else {
                res.add(String.valueOf(node.val));
                buildString(node.left, res);
                buildString(node.right, res);
            }
        }
    
        // Decodes your encoded data to tree.
        public TreeNode deserialize(String data) {
            String[] nodeValues = data.split(",");
            index = 0;
            return buildTree(nodeValues);
        }
    
        private int index;
        private TreeNode buildTree(String[] nodeValues) {
            if (nodeValues[index].equals("N")) {
                index++;
                return null;
            }
            TreeNode node = new TreeNode(Integer.parseInt(nodeValues[index]));
            index++;
            node.left = buildTree(nodeValues);
            node.right = buildTree(nodeValues);
            return node;
        }
    }
}
