# Problem: K-th Largest Perfect Subtree Size in Binary Tree
# Approach: python DFS
# Source: https://leetcode.com/problems/k-th-largest-perfect-subtree-size-in-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right
class Solution3319_KThLargestPerfectSubtreeSizeInBinaryTree_Approach2:
    def check_perfect_subtree(self, node):
        if node is None:
            return (False, 0, 0)

        # leaf node
        if node.left is None and node.right is None:
            self.perfect_subtrees.append(1)
            return (True, 1, 1)

        # missing either children
        if node.left is None or node.right is None:
            _, left_height, left_size = self.check_perfect_subtree(node.left)
            _, right_height, right_size = self.check_perfect_subtree(node.right)
            return (False, max(left_height, right_height) + 1, left_size + right_size + 1)

        is_left_perfect, left_height, left_size = self.check_perfect_subtree(node.left)
        is_right_perfect, right_height, right_size = self.check_perfect_subtree(node.right)

        # curr. subtree is perfect iff 
        # both left and right subtrees are perfect and have the same height
        if is_left_perfect and is_right_perfect and left_height == right_height:
            tree_size = left_size + right_size + 1
            self.perfect_subtrees.append(tree_size)
            return (True, left_height + 1, tree_size)
        return (False, max(left_height, right_height) + 1, left_size + right_size + 1)

    def kthLargestPerfectSubtree(self, root: Optional[TreeNode], k: int) -> int:
        # For a subtree to form a perfect binary subtree, 
        # its children should also be perfect binary subtrees.

        # Check recursively that both the node and its children are perfect binary subtrees.
        self.perfect_subtrees = []
        self.check_perfect_subtree(root)

        # Gather all the perfect binary subtrees and return the kth largest.
        self.perfect_subtrees.sort(reverse=True)
        return self.perfect_subtrees[k - 1] if len(self.perfect_subtrees) >= k else -1
