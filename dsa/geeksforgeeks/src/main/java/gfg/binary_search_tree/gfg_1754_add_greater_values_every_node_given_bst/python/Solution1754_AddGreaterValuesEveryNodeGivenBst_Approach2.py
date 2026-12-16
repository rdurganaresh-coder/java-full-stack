# Problem: Add Greater Values Every Node Given Bst
# Source: https://www.geeksforgeeks.org/add-greater-values-every-node-given-bst/

# Given a Binary Search Tree (BST), the task is to modify it so that all greater and equal values in
# the given BST are added to every node.
# Examples:
# Input:
# Output:
# Explanation: The above tree represents the greater sum tree where each node contains the sum of all
# nodes greater than or equal to that node in original tree.
# The root node 50  becomes 260 (sum of 50 + 60 + 70 + 80).
# The left child of 50 becomes 330 (sum of 30 + 40 + 50 + 60 + 70 + 80).
# The right child of 50 becomes 150 (70 + 80) and so on.
# Table of Content
# [Naive Approach] Sum for Each Node - O(n^2) Time and O(n) Space
# [Expected Approach] Using Single Traversal - O(n) Time and O(h) Space

# Python program to transform a 
# BST to sum tree
class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

def transformToGreaterSumTree(root, sum):
    if root is None:
        return

    # Traverse the right subtree first
    # (larger values)
    transformToGreaterSumTree(root.right, sum)

    # Update the sum and the current node's value
    sum[0] += root.data
    root.data = sum[0]

    # Traverse the left subtree (smaller values)
    transformToGreaterSumTree(root.left, sum)

def transformTree(root):

      # Initialize the cumulative sum
    sum = [0]  
    transformToGreaterSumTree(root, sum)
    return root

def inorder(root):
    if root is None:
        return
    inorder(root.left)
    print(root.data, end=" ")
    inorder(root.right)

if __name__ == "__main__":

    # Representation of input binary tree:
    #           50
    #         /    \
    #        30    70
    #      /  \     / \  
    #     20  40  60  80
    root = Node(50)
    root.left = Node(30)
    root.right = Node(70)
    root.left.left = Node(20)
    root.left.right = Node(40)
    root.right.left = Node(60)
    root.right.right = Node(80)

    root = transformTree(root)
    inorder(root)
