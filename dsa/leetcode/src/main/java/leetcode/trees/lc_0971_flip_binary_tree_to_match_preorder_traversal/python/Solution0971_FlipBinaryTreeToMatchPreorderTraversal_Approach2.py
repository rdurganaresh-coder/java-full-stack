# Problem: Flip Binary Tree To Match Preorder Traversal
# Approach: python3
# Source: https://leetcode.com/problems/flip-binary-tree-to-match-preorder-traversal/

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
class Solution0971_FlipBinaryTreeToMatchPreorderTraversal_Approach2:
    def flipMatchVoyage(self, root: Optional[TreeNode], voyage: List[int]) -> List[int]:
        flipped_nodes = []

        idx = 0
        def dfs(node):
            nonlocal idx
            if node.val != voyage[idx]:
                # impossible
                return False

            idx += 1
            if node.left and node.right:
                # two children exist
                if voyage[idx] == node.right.val:
                    # flip needed
                    flipped_nodes.append(node.val)
                    if not dfs(node.right):
                        return False
                    if not dfs(node.left):
                        return False
                elif voyage[idx] == node.left.val:
                    # no flip needed
                    if not dfs(node.left):
                        return False
                    if not dfs(node.right):
                        return False
                else:
                    # neither matched
                    return False
            else:
                # only 1 or no child
                if node.left:
                    if not dfs(node.left):
                        return False
                elif node.right:
                    if not dfs(node.right):
                        return False

            return True

        if not dfs(root):
            return [-1]

        return flipped_nodes
