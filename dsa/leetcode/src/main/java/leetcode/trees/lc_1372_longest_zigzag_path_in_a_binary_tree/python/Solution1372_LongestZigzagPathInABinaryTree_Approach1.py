# Problem: Longest ZigZag Path in a Binary Tree
# Approach: Official Editorial #1
# Source: https://leetcode.com/problems/longest-zigzag-path-in-a-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution1372_LongestZigzagPathInABinaryTree_Approach1:
    def longestZigZag(self, root: Optional[TreeNode]) -> int:
        self.pathLength = 0

        def dfs(node, goLeft, steps):
            if node:
                self.pathLength = max(self.pathLength, steps)
                if goLeft:
                    dfs(node.left, False, steps + 1)
                    dfs(node.right, True, 1)
                else:
                    dfs(node.left, False, 1)
                    dfs(node.right, True, steps + 1)

        dfs(root, True, 0)
        return self.pathLength
