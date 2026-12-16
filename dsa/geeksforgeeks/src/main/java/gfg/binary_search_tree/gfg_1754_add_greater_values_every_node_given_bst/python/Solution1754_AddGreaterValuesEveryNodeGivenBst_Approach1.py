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

# Python program to transform a BST
# to sum tree

class Node:
    def __init__(self, value):
        self.data = value
        self.left = None
        self.right = None

# Function to find nodes having greater 
# value than current node.
def findGreaterNodes(root, curr, map):
    if root is None:
        return

    # if value is greater than equal to node, 
    # then increment it in the map
    if root.data >= curr.data:
        map[curr] += root.data

    findGreaterNodes(root.left, curr, map)
    findGreaterNodes(root.right, curr, map)

def transformToGreaterSumTree(curr, root, map):
    if curr is None:
        return

    # Find all nodes greater than current node
    map[curr] = 0
    findGreaterNodes(root, curr, map)

    # Recursively check for left and right subtree.
    transformToGreaterSumTree(curr.left, root, map)
    transformToGreaterSumTree(curr.right, root, map)

# Function to update value of each node.
def preOrderTrav(root, map):
    if root is None:
        return

    root.data = map.get(root, root.data)

    preOrderTrav(root.left, map)
    preOrderTrav(root.right, map)

def transformTree(root):

    # map to store greater sum for each node.
    map = {}
    transformToGreaterSumTree(root, root, map)

    # update the value of nodes
    preOrderTrav(root, map)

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
    #      /  \    / \  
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
