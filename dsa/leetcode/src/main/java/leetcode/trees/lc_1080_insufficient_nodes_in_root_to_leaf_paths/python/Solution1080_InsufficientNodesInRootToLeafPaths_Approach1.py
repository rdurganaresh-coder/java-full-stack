# Problem: Insufficient Nodes in Root to Leaf Paths
# Approach:  How to Prune a Binary Tree Like a Pro
# Source: https://leetcode.com/problems/insufficient-nodes-in-root-to-leaf-paths/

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
class Solution1080_InsufficientNodesInRootToLeafPaths_Approach1:
    def sufficientSubset(self, root: Optional[TreeNode], limit: int) -> Optional[TreeNode]:

        def dfs(node,path_sum):
            if not node:
                return False

            curr = path_sum + node.val

            if not node.left and not node.right:
                return curr >= limit

            left_good = dfs(node.left,curr)
            right_good = dfs(node.right,curr)

            if not left_good:
                node.left = None
            if not right_good:
                node.right = None

            return left_good or right_good

        return root if dfs(root,0) else None
