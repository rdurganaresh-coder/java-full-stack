# Problem: Binary Tree Preorder Traversal
# Approach: 🔥Easiest Way | Beginner Friendly | Dry Run with Diagrams | Beats 100%
# Source: https://leetcode.com/problems/binary-tree-preorder-traversal/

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
from typing import Optional, List

class Solution0144_BinaryTreePreorderTraversal_Approach3:
    def preorderTraversal(self, root: Optional[TreeNode]) -> List[int]:
        result = []

        def preorder_helper(node):
            if not node:
                return
            result.append(node.val)
            preorder_helper(node.left)
            preorder_helper(node.right)

        preorder_helper(root)
        return result
