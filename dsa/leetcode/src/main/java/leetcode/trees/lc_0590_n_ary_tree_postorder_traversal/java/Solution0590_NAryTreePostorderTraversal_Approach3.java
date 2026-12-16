package leetcode.trees.lc_0590_n_ary_tree_postorder_traversal.java;

// Problem: N-ary Tree Postorder Traversal
// Approach 3/3: Official Editorial #3
// Source: https://leetcode.com/problems/n-ary-tree-postorder-traversal/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #590 - N-ary Tree Postorder Traversal (Easy)
 *
 * Given the root of an n-ary tree, return the postorder traversal of its nodes' values.
 *
 * Nary-Tree input serialization is represented in their level order traversal. Each group of children is
 * separated by the null value (See examples)
 *
 * Example 1:
 *
 * Input: root = [1,null,3,2,4,null,5,6]
 * Output: [5,6,3,2,4,1]
 *
 * Example 2:
 *
 * Input: root = [1,null,2,3,4,5,null,null,6,7,null,8,null,9,10,null,null,11,null,12,null,13,null,null,14]
 * Output: [2,6,14,11,7,3,12,8,4,13,9,10,5,1]
 *
 * Constraints:
 *
 * - The number of nodes in the tree is in the range [0, 10^4].
 *
 * - 0 <= Node.val <= 10^4
 *
 * - The height of the n-ary tree is less than or equal to 1000.
 *
 * Follow up: Recursive solution is trivial, could you do it iteratively?
 */
public class Solution0590_NAryTreePostorderTraversal_Approach3 {

    public List<Integer> postorder(Node root) {
        List<Integer> result = new ArrayList<>();

        // If the root is null, return the empty list
        if (root == null) return result;

        Stack<Node> nodeStack = new Stack<>(); // Stack for traversal
        Stack<Node> reverseStack = new Stack<>(); // Stack to reverse the order

        nodeStack.push(root);

        // Traverse the tree using the nodeStack
        while (!nodeStack.isEmpty()) {
            Node currentNode = nodeStack.pop();
            reverseStack.push(currentNode);

            // Push all the children of the current node to nodeStack
            for (Node child : currentNode.children) {
                nodeStack.push(child);
            }
        }

        // Pop nodes from reverseStack and add their values to the result list
        while (!reverseStack.isEmpty()) {
            Node currentNode = reverseStack.pop();
            result.add(currentNode.val);
        }

        return result;
    }
}
