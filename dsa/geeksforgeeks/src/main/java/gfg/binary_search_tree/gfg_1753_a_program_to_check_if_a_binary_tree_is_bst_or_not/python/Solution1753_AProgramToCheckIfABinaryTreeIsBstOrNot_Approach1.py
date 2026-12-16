# Problem: A Program To Check If A Binary Tree Is Bst Or Not
# Source: https://www.geeksforgeeks.org/a-program-to-check-if-a-binary-tree-is-bst-or-not/

# Given the root of a binary tree, check whether it is a Binary Search Tree (BST) or not. A binary
# tree is considered a BST if it satisfies the following properties:
# All nodes in the left subtree of a node have values less than the node's value.
# All nodes in the right subtree of a node have values greater than the node's value.
# Both the left and right subtrees are also Binary Search Trees.
# Return true if the given binary tree is a BST; otherwise, return false.
# Examples:
# Input:
# Output: falseExplanation: In the right subtree of node 10, all values must be greater than 10, but 9
# < 10. Hence, the tree is not a BST.
# Output: trueExplanation: Every node satisfies the BST property. Hence, the given binary tree is a
# valid BST.
# Table of Content
# Using Specified range of Min and Max Values - O(n) Time and O(h) Space
# Using Inorder Traversal - O(n) Time and O(h) Space
# Using Morris Traversal - O(n) Time and O(1) Space

# Node structure
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

# Helper function to check if a tree is
# BST within a given range
def isBstUtil(node, min_val, max_val):
    if node is None:
        return True

    # If the current node's data 
    # is not in the valid range, return false
    if node.data < min_val or node.data > max_val:
        return False

    # Recursively check the left and 
    # right subtrees with updated ranges
    return (isBstUtil(node.left, min_val, node.data - 1) and
            isBstUtil(node.right, node.data + 1, max_val))

# Function to check if the entire binary tree is a BST
def isBST(root):
    return isBstUtil(root, float('-inf'), float('inf'))

if __name__ == "__main__":

    # Create a sample binary tree
    #     10
    #    /  \
    #   5    20
    #        / \
    #       9   25

    root = Node(10)
    root.left = Node(5)
    root.right = Node(20)
    root.right.left = Node(9)
    root.right.right = Node(25)

    if isBST(root):
        print("true")
    else:
        print("false")
