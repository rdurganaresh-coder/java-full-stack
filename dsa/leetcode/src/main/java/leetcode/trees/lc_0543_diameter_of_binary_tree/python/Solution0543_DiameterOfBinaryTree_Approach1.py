# Problem: Diameter of Binary Tree
# Approach: 【Video】Using DFS - Step by Step Algorithm
# Source: https://leetcode.com/problems/diameter-of-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0543_DiameterOfBinaryTree_Approach1:
    def diameterOfBinaryTree(self, root: Optional[TreeNode]) -> int:
        res = 0

        def dfs(root):
            if not root:
                return 0

            l = dfs(root.left)
            r = dfs(root.right)

            nonlocal res
            res = max(res, l + r)

            return 1 + max(l, r)

        dfs(root)
        return res
