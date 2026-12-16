# Problem: Binary Tree Maximum Path Sum
# Approach: [Beats 100%🔥] | Hard problem made Easy🚀 | Java, C++, Python, JavaScript
# Source: https://leetcode.com/problems/binary-tree-maximum-path-sum/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0124_BinaryTreeMaximumPathSum_Approach2:
    def maxPathSum(self, root: Optional[TreeNode]) -> int:
        self.ans = float('-inf')

        def dfs(node):
            if not node:
                return 0
            left = max(dfs(node.left), 0)
            right = max(dfs(node.right), 0)
            self.ans = max(self.ans, node.val + left + right)
            return node.val + max(left, right)

        dfs(root)
        return self.ans
