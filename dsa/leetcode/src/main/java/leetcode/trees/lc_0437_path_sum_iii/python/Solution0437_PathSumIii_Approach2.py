# Problem: Path Sum III
# Approach: 🌳 From DFS at Every Node to Optimal Prefix Sum on Trees | Beats 100% | O(N²) → O(N) | C++
# Source: https://leetcode.com/problems/path-sum-iii/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0437_PathSumIii_Approach2:

    def pathSum(self, root, targetSum):

        self.ans = 0

        # Counts all valid paths starting from the current node.
        def dfs(node, cur):

            if not node:
                return

            cur += node.val

            if cur == targetSum:
                self.ans += 1

            dfs(node.left, cur)
            dfs(node.right, cur)

        if not root:
            return 0

        stack = [root]

        # Every node becomes a starting point.
        while stack:

            node = stack.pop()

            dfs(node, 0)

            if node.left:
                stack.append(node.left)

            if node.right:
                stack.append(node.right)

        return self.ans
