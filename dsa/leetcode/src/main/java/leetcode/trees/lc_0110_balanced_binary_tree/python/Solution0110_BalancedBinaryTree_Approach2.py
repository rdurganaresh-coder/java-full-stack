# Problem: Balanced Binary Tree
# Approach: 【Video】3 points to solve this question
# Source: https://leetcode.com/problems/balanced-binary-tree/

from __future__ import annotations
import bisect, collections, functools, heapq, itertools, math
from collections import Counter, defaultdict, deque
from typing import *


class Solution0110_BalancedBinaryTree_Approach2:
    def isBalanced(self, root: Optional[TreeNode]) -> bool:

        def dfs(root):
            if not root:
                return [True, 0]

            left_balanced, left_height = dfs(root.left)
            right_balanced, right_height = dfs(root.right)

            is_balanced = left_balanced and right_balanced and abs(left_height - right_height) <= 1

            return [is_balanced, 1 + max(left_height, right_height)]

        return dfs(root)[0]
