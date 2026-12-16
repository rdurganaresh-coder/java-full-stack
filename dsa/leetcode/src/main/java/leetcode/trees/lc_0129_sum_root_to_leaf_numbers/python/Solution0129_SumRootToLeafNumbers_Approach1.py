# Problem: Sum Root to Leaf Numbers
# Approach: [Beats 100%🔥] | Easiest Explanation and Code🌲| Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/sum-root-to-leaf-numbers/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0129_SumRootToLeafNumbers_Approach1:
    def sumNumbers(self, root: Optional[TreeNode]) -> int:
        def dfs(node, path):
            if not node:
                return 0
            path = path * 10 + node.val
            if not node.left and not node.right:
                return path
            return dfs(node.left, path) + dfs(node.right, path)

        return dfs(root, 0)
