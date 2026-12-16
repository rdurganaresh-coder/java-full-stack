# Problem: House Robber III
# Approach: Python3 | Recursive DFS | Dynamic Programming🔥
# Source: https://leetcode.com/problems/house-robber-iii/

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
class Solution0337_HouseRobberIii:
    def rob(self, root: Optional[TreeNode]) -> int:
        def dfs(curr):
            if curr is None:
                return 0, 0

            left = dfs(curr.left)
            right = dfs(curr.right)

            rob = curr.val + left[1] + right[1]  # Rob now means can't rob its children.
            skip = max(left[0], left[1]) + max(right[0], right[1])

            return rob, skip
        return max(dfs(root))
