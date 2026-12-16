# Problem: Maximum Binary Tree II
# Approach: Python, 0(N) solution
# Source: https://leetcode.com/problems/maximum-binary-tree-ii/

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
class Solution0998_MaximumBinaryTreeIi_Approach1:

    def insertIntoMaxTree(self, root: Optional[TreeNode], val: int) -> Optional[TreeNode]:

        def dfs(node):
            if not node:
                return TreeNode(val)
            if node.val > val:
                node.right = dfs(node.right)
                return node
            temp = TreeNode(val)
            temp.left = node
            return temp
        return dfs(root)
