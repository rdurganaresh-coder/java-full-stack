# Problem: Balanced Binary Tree
# Approach: Bottom-Up DFS - Sentinel Value Approach O(N) | Beats 100% [Multi kanguage]
# Source: https://leetcode.com/problems/balanced-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


#py3
class Solution0110_BalancedBinaryTree_Approach1:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:
        def dfs(node):
            if not node:
                return 0

            left = dfs(node.left)
            if left == -1: return -1

            right = dfs(node.right)
            if right == -1: return -1

            if abs(left - right) > 1:
                return -1

            return 1 + max(left, right)

        return dfs(root) != -1
