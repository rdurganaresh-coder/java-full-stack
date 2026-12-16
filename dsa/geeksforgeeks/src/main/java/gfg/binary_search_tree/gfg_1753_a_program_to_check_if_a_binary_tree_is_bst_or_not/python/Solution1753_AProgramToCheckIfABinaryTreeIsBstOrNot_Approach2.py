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

# Recursive Function for inorder traversal
def inorder(root, prev):
    if root is None:
        return True

    # Recursively check the left subtree
    if not inorder(root.left, prev):
        return False

    # Check the current node value 
    # against the previous value
    if prev[0] >= root.data:
        return False

    prev[0] = root.data

    # Recursively check the right subtree
    return inorder(root.right, prev)

# Function to check if the entire binary tree is a BST
def isBST(root):
    prev = [float('-inf')]
    return inorder(root, prev)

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
