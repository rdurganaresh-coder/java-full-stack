# Problem: Maximum Product of Splitted Binary Tree
# Approach: DFS twice|beats 100%
# Source: https://leetcode.com/problems/maximum-product-of-splitted-binary-tree/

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
class Solution1339_MaximumProductOfSplittedBinaryTree_Approach2:
    def maxProduct(self, root: Optional[TreeNode]) -> int:
        ans, total=-inf, 0
        def dfs(root):
            nonlocal ans, total
            if not root: return 0
            Sum=root.val+dfs(root.left)+dfs(root.right)
            ans=max(ans, (total-Sum)*Sum)
            return Sum
        total=dfs(root)
        dfs(root)
        return ans%(10**9+7)
