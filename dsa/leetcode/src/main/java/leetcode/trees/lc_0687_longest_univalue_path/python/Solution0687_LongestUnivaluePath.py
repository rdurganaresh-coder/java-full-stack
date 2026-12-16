# Problem: Longest Univalue Path
# Approach: [Beats 95.43% 🔥] | Beginner Friendly Solution 🚀 | Java, Python, C++, JavaScript
# Source: https://leetcode.com/problems/longest-univalue-path/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0687_LongestUnivaluePath:
    def longestUnivaluePath(self, root):
        self.max = 0

        def dfs(node):
            if not node:
                return 0

            left = dfs(node.left)
            right = dfs(node.right)

            left_arrow = right_arrow = 0
            if node.left and node.left.val == node.val:
                left_arrow = left
            if node.right and node.right.val == node.val:
                right_arrow = right

            self.max = max(self.max, left_arrow + right_arrow + 1)
            return max(left_arrow, right_arrow) + 1

        dfs(root)
        return self.max - 1 if self.max > 0 else 0
