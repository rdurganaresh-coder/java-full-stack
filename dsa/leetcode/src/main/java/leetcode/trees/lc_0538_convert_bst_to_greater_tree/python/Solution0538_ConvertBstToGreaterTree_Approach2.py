# Problem: Convert BST to Greater Tree
# Approach: DFS Solution
# Source: https://leetcode.com/problems/convert-bst-to-greater-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


from typing import Optional

# Definition for a binary tree node.
# class TreeNode:
#     def __init__(self, val=0, left=None, right=None):
#         self.val = val
#         self.left = left
#         self.right = right

class Solution0538_ConvertBstToGreaterTree_Approach2:
    def convertBST(self, root: Optional[TreeNode]) -> Optional[TreeNode]:
        self.t = 0
        self.dfs(root)
        return root

    def dfs(self, root):
        if not root:
            return

        self.dfs(root.right)

        self.t += root.val
        root.val = self.t

        self.dfs(root.left)
