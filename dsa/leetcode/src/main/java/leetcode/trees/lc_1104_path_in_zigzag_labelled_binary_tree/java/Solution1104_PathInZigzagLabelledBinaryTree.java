package leetcode.trees.lc_1104_path_in_zigzag_labelled_binary_tree.java;

// Problem: Path In Zigzag Labelled Binary Tree
// Approach 1/1: Easy to understand -Using Bit Manipulation (Interviewer will be impressed ✨✨)
// Source: https://leetcode.com/problems/path-in-zigzag-labelled-binary-tree/

import java.util.*;

/**
 * [PROBLEM STATEMENT]
 * #1104 - Path In Zigzag Labelled Binary Tree (Medium)
 *
 * In an infinite binary tree where every node has two children, the nodes are labelled in row order.
 *
 * In the odd numbered rows (ie., the first, third, fifth,...), the labelling is left to right, while in the
 * even numbered rows (second, fourth, sixth,...), the labelling is right to left.
 *
 * Given the label of a node in this tree, return the labels in the path from the root of the tree to the
 * node with that label.
 *
 * Example 1:
 *
 * Input: label = 14
 * Output: [1,3,4,14]
 *
 * Example 2:
 *
 * Input: label = 26
 * Output: [1,2,6,10,26]
 *
 * Constraints:
 *
 * - 1 <= label <= 10^6
 */
public class Solution1104_PathInZigzagLabelledBinaryTree {
    public List<Integer> pathInZigZagTree(int label) {
        List<Integer> l = new ArrayList<>();
        int i = Integer.toBinaryString(label).length()-1;
        while(label>1) {
            l.add(label);
            i--;
            label = label>>1;
            label = label^((1<<i)-1);
        }
        l.add(1);
        Collections.reverse(l);
        return l;
    }
}
