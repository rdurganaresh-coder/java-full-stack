# Problem: Binary Tree Paths
# Approach: 🔥SUPER EASY BEGINNERS 👏
# Source: https://leetcode.com/problems/binary-tree-paths/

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
class Solution0257_BinaryTreePaths_Approach1:
    def binaryTreePaths(self, root: Optional[TreeNode]) -> List[str]:
        sol = []

        temp = []
        def dfs(curr):
            if not curr:
                return
            temp.append(str(curr.val))
            if not curr.right and not curr.left:
                sol.append("->".join(temp))

            else:
                dfs(curr.right)
                dfs(curr.left)

            temp.pop()

        dfs(root)
        return sol
